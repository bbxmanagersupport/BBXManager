package com.beybladeX.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A built Beyblade X combo: one Blade + one Ratchet + one Bit.
 * Stats are the sum/average of the three parts.
 */
@Entity(tableName = "my_beys")
data class Beyblade(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val isCx: Boolean = false,
    val bladeId: String,               // BLADE, MAIN_BLADE, or METAL_BLADE
    val assistBladeId: String? = null, // CX only
    val overBladeId: String?   = null, // Metal Blade CX only
    val lockChipId: String?    = null, // CX only
    val ratchetId: String?     = null, // null for Ratchet-Integrated-Blade combos
    val bitId: String?         = null, // null for Ratchet-Integrated-Bit combos
    // Computed combined stats (stored for quick display)
    val totalAttack: Int,
    val totalDefense: Int,
    val totalStamina: Int,
    val totalBalance: Int,
    val totalBurstResistance: Int = 0,
    val totalWeight: Float
)
