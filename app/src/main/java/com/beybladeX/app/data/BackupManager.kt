package com.beybladeX.app.data

import android.app.Application
import android.net.Uri
import androidx.room.withTransaction
import com.google.gson.GsonBuilder
import com.google.gson.annotations.SerializedName
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// ── Backup data classes ───────────────────────────────────────────────────────

data class BackupFile(
    @SerializedName("version")     val version: Int = 1,
    @SerializedName("exported_at") val exportedAt: String,
    @SerializedName("owned_parts") val ownedParts: List<OwnedPartBackup>,
    @SerializedName("combos")      val combos: List<ComboBackup>
)

data class OwnedPartBackup(
    @SerializedName("part_id")  val partId: String,
    @SerializedName("quantity") val quantity: Int
)

data class ComboBackup(
    @SerializedName("name")                   val name: String,
    @SerializedName("is_cx")                  val isCx: Boolean,
    @SerializedName("blade_id")               val bladeId: String,
    @SerializedName("assist_blade_id")        val assistBladeId: String?,
    @SerializedName("over_blade_id")          val overBladeId: String?,
    @SerializedName("lock_chip_id")           val lockChipId: String?,
    @SerializedName("ratchet_id")             val ratchetId: String?,
    @SerializedName("bit_id")                 val bitId: String?,
    @SerializedName("total_attack")           val totalAttack: Int,
    @SerializedName("total_defense")          val totalDefense: Int,
    @SerializedName("total_stamina")          val totalStamina: Int,
    @SerializedName("total_balance")          val totalBalance: Int,
    @SerializedName("total_burst_resistance") val totalBurstResistance: Int,
    @SerializedName("total_weight")           val totalWeight: Float
)

data class ImportResult(val parts: Int, val combos: Int)

// ── BackupManager ─────────────────────────────────────────────────────────────

class BackupManager(app: Application) {

    private val db   = AppDatabase.getInstance(app)
    private val resolver = app.contentResolver
    private val gson = GsonBuilder().setPrettyPrinting().create()

    /** Suggested filename for the export dialog, e.g. bbx_backup_2026-05-22.json */
    fun suggestFilename(): String {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        return "bbx_backup_$date.json"
    }

    /**
     * Serialises all owned parts and saved combos to a JSON file at [uri].
     * Returns the total number of exported items.
     */
    suspend fun exportBackup(uri: Uri): Result<Int> = runCatching {
        val ownedParts = db.ownedPartDao().getAllOnce()
            .map { OwnedPartBackup(it.partId, it.quantity) }

        val combos = db.beybladeDao().getAllOnce().map { bey ->
            ComboBackup(
                name                = bey.name,
                isCx                = bey.isCx,
                bladeId             = bey.bladeId,
                assistBladeId       = bey.assistBladeId,
                overBladeId         = bey.overBladeId,
                lockChipId          = bey.lockChipId,
                ratchetId           = bey.ratchetId,
                bitId               = bey.bitId,
                totalAttack         = bey.totalAttack,
                totalDefense        = bey.totalDefense,
                totalStamina        = bey.totalStamina,
                totalBalance        = bey.totalBalance,
                totalBurstResistance = bey.totalBurstResistance,
                totalWeight         = bey.totalWeight
            )
        }

        val backup = BackupFile(
            exportedAt = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).format(Date()),
            ownedParts = ownedParts,
            combos     = combos
        )

        resolver.openOutputStream(uri)?.use { out ->
            out.write(gson.toJson(backup).toByteArray(Charsets.UTF_8))
        } ?: error("Impossibile aprire il file in scrittura")

        ownedParts.size + combos.size
    }

    /**
     * Reads a JSON backup from [uri] and atomically replaces all owned parts and combos.
     * Returns the count of restored items.
     */
    suspend fun importBackup(uri: Uri): Result<ImportResult> = runCatching {
        val json = resolver.openInputStream(uri)?.use { it.reader().readText() }
            ?: error("Impossibile aprire il file")

        val backup = gson.fromJson(json, BackupFile::class.java)
        require(backup.version == 1) { "Versione file non supportata (v${backup.version})" }

        db.withTransaction {
            db.ownedPartDao().deleteAll()
            db.beybladeDao().deleteAll()

            if (backup.ownedParts.isNotEmpty()) {
                db.ownedPartDao().insertAll(
                    backup.ownedParts.map { OwnedPart(partId = it.partId, quantity = it.quantity) }
                )
            }

            if (backup.combos.isNotEmpty()) {
                db.beybladeDao().insertAll(
                    backup.combos.map { c ->
                        Beyblade(
                            id                   = 0, // auto-generate new ID
                            name                 = c.name,
                            isCx                 = c.isCx,
                            bladeId              = c.bladeId,
                            assistBladeId        = c.assistBladeId,
                            overBladeId          = c.overBladeId,
                            lockChipId           = c.lockChipId,
                            ratchetId            = c.ratchetId,
                            bitId                = c.bitId,
                            totalAttack          = c.totalAttack,
                            totalDefense         = c.totalDefense,
                            totalStamina         = c.totalStamina,
                            totalBalance         = c.totalBalance,
                            totalBurstResistance = c.totalBurstResistance,
                            totalWeight          = c.totalWeight
                        )
                    }
                )
            }
        }

        ImportResult(backup.ownedParts.size, backup.combos.size)
    }
}
