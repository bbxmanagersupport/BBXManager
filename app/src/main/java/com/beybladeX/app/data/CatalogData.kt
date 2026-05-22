package com.beybladeX.app.data

/**
 * Pre-loaded Beyblade X catalog.
 * Sources: official Takara Tomy / Hasbro Beyblade X product listings.
 * Stats are relative values (1-10) derived from community tier lists.
 */
object CatalogData {
    val allParts: List<BeyPart> = listOf(

        // ── BLADES ──────────────────────────────────────────────────────────
        BeyPart("b_dranzer", "Dranzer G", PartType.BLADE, SpinDirection.RIGHT,
            attack = 7, defense = 5, stamina = 6, balance = 6, weight = 28.5f,
            description = "Iconic phoenix-wing blade with strong stamina attributes."),

        BeyPart("b_dragoon", "Dragoon G", PartType.BLADE, SpinDirection.RIGHT,
            attack = 9, defense = 4, stamina = 5, balance = 5, weight = 27.0f,
            description = "High-attack dragon blade with aggressive movement."),

        BeyPart("b_driger", "Driger G", PartType.BLADE, SpinDirection.RIGHT,
            attack = 6, defense = 8, stamina = 5, balance = 6, weight = 29.0f,
            description = "Tiger-shaped defense blade with solid weight."),

        BeyPart("b_wolborg", "Wolborg G", PartType.BLADE, SpinDirection.LEFT,
            attack = 5, defense = 6, stamina = 9, balance = 7, weight = 26.5f,
            description = "Wolf-fanged stamina blade with left-spin advantage."),

        BeyPart("b_xcalibur", "Knight Shield", PartType.BLADE, SpinDirection.RIGHT,
            attack = 8, defense = 7, stamina = 5, balance = 6, weight = 30.0f,
            description = "Heavy balanced blade with burst-resistant design."),

        BeyPart("b_cobalt", "Cobalt Drake", PartType.BLADE, SpinDirection.RIGHT,
            attack = 6, defense = 9, stamina = 6, balance = 7, weight = 31.0f,
            description = "Massive defense-type blade for endurance battles."),

        BeyPart("b_hells", "Hell's Hammer", PartType.BLADE, SpinDirection.RIGHT,
            attack = 10, defense = 3, stamina = 4, balance = 4, weight = 26.0f,
            description = "Pure attack blade — high risk, high reward."),

        BeyPart("b_wizard", "Wizard Arrow", PartType.BLADE, SpinDirection.LEFT,
            attack = 4, defense = 5, stamina = 10, balance = 8, weight = 25.0f,
            description = "Ultra-lightweight stamina blade in left-spin."),

        // ── RATCHETS ────────────────────────────────────────────────────────
        BeyPart("r_3_60", "3-60", PartType.RATCHET, SpinDirection.RIGHT,
            attack = 6, defense = 6, stamina = 6, balance = 7, weight = 8.2f,
            description = "3-blade ratchet at 60-height. Versatile all-rounder."),

        BeyPart("r_4_80", "4-80", PartType.RATCHET, SpinDirection.RIGHT,
            attack = 5, defense = 7, stamina = 7, balance = 8, weight = 9.0f,
            description = "4-blade wide ratchet offering excellent stability."),

        BeyPart("r_5_60", "5-60", PartType.RATCHET, SpinDirection.RIGHT,
            attack = 8, defense = 5, stamina = 5, balance = 5, weight = 8.5f,
            description = "5-pointed aggressive ratchet for attack combos."),

        BeyPart("r_9_60", "9-60", PartType.RATCHET, SpinDirection.RIGHT,
            attack = 4, defense = 6, stamina = 9, balance = 8, weight = 9.5f,
            description = "9-blade ratchet tuned for maximum stamina."),

        BeyPart("r_4_60", "4-60", PartType.RATCHET, SpinDirection.RIGHT,
            attack = 7, defense = 6, stamina = 6, balance = 6, weight = 8.8f,
            description = "Compact 4-blade ratchet with solid attack support."),

        BeyPart("r_3_80", "3-80", PartType.RATCHET, SpinDirection.RIGHT,
            attack = 5, defense = 8, stamina = 6, balance = 7, weight = 9.2f,
            description = "Tall 3-blade ratchet with defensive posture."),

        // ── BITS ────────────────────────────────────────────────────────────
        BeyPart("bit_flat", "Flat", PartType.BIT, SpinDirection.RIGHT,
            attack = 9, defense = 3, stamina = 4, balance = 3, weight = 2.5f,
            description = "Flat tip causes erratic aggressive movement."),

        BeyPart("bit_ball", "Ball", PartType.BIT, SpinDirection.RIGHT,
            attack = 4, defense = 7, stamina = 7, balance = 8, weight = 2.8f,
            description = "Rounded ball tip for smooth, stable movement."),

        BeyPart("bit_point", "Point", PartType.BIT, SpinDirection.RIGHT,
            attack = 5, defense = 5, stamina = 9, balance = 7, weight = 2.3f,
            description = "Sharp point for minimal friction and max spin time."),

        BeyPart("bit_hexa", "Hexa", PartType.BIT, SpinDirection.RIGHT,
            attack = 7, defense = 6, stamina = 5, balance = 6, weight = 2.9f,
            description = "Hexagonal tip balancing attack and stability."),

        BeyPart("bit_rush", "Rush", PartType.BIT, SpinDirection.RIGHT,
            attack = 10, defense = 2, stamina = 3, balance = 2, weight = 2.4f,
            description = "Aggressive rubber flat for maximum attack power."),

        BeyPart("bit_taper", "Taper", PartType.BIT, SpinDirection.RIGHT,
            attack = 3, defense = 6, stamina = 8, balance = 9, weight = 2.6f,
            description = "Tapered tip providing exceptional balance."),

        BeyPart("bit_orb", "Orb", PartType.BIT, SpinDirection.RIGHT,
            attack = 5, defense = 9, stamina = 6, balance = 7, weight = 3.1f,
            description = "Large orb tip with superior defense against impacts."),

        BeyPart("bit_spike", "Spike", PartType.BIT, SpinDirection.RIGHT,
            attack = 6, defense = 4, stamina = 9, balance = 6, weight = 2.2f,
            description = "Thin spike for prolonged spin in stamina battles.")
    )
}
