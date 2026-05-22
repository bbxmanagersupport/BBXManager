package com.beybladeX.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class PartType { BLADE, RATCHET, BIT, ASSIST_BLADE, MAIN_BLADE, METAL_BLADE, OVER_BLADE, LOCK_CHIP, RATCHET_INTEGRATED_BIT, RATCHET_INTEGRATED_BLADE }
enum class SpinDirection { LEFT, RIGHT }

@Entity(tableName = "catalog_parts")
data class BeyPart(
    @PrimaryKey val id: String,
    val name: String,
    val type: PartType,
    val spinDirection: SpinDirection = SpinDirection.RIGHT,
    // Stats (1-10 scale)
    val attack: Int = 0,
    val defense: Int = 0,
    val stamina: Int = 0,
    val balance: Int = 0,           // Dash stat
    val burstResistance: Int = 0,
    val weight: Float = 0f,        // grams
    val system: String = "",      // "Basic Line", "Custom Line", "Unique Line"
    val description: String = "",
    val imageUrl: String? = null,
    val aliases: String? = null,        // comma-separated alternative/reskin names, e.g. "T-Rex,TRex"
    val releaseDateJp: String? = null,  // e.g. "March 28, 2024"
    val availability: String? = null,   // newline-separated product list, e.g. "BX-01 DranSword 3-60F\nBX-14 Random Booster Vol. 1"
)

val PartType.displayName: String get() = when (this) {
    PartType.BLADE                    -> "Blade"
    PartType.MAIN_BLADE               -> "Main Blade"
    PartType.ASSIST_BLADE             -> "Assist Blade"
    PartType.METAL_BLADE              -> "Metal Blade"
    PartType.OVER_BLADE               -> "Over Blade"
    PartType.RATCHET                  -> "Ratchet"
    PartType.BIT                      -> "Bit"
    PartType.LOCK_CHIP                -> "Lock Chip"
    PartType.RATCHET_INTEGRATED_BIT   -> "Ratchet Bit"
    PartType.RATCHET_INTEGRATED_BLADE -> "Ratchet Blade"
}

val SpinDirection.displayName: String get() = when (this) {
    SpinDirection.LEFT  -> "Left Spin"
    SpinDirection.RIGHT -> "Right Spin"
}
