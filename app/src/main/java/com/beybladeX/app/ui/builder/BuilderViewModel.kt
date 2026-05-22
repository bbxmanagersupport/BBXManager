package com.beybladeX.app.ui.builder

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.beybladeX.app.data.*import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

private data class PartSelection(
    val blade: BeyPart?,
    val assistBlade: BeyPart?,
    val overBlade: BeyPart?,
    val lockChip: BeyPart?,
)

class BuilderViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = BeyRepository(app)

    // ── Part lists ─────────────────────────────────────────────────────────

    /** All primary blade types: Blade + Main Blade + Metal Blade + Ratchet-Integrated-Blade */
    val allBlades: StateFlow<List<BeyPart>> = combine(
        repo.getPartsByType(PartType.BLADE),
        repo.getPartsByType(PartType.MAIN_BLADE),
        repo.getPartsByType(PartType.METAL_BLADE),
        repo.getPartsByType(PartType.RATCHET_INTEGRATED_BLADE)
    ) { blades, mains, metals, ribs -> (blades + mains + metals + ribs).sortedBy { it.name } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val assistBlades: StateFlow<List<BeyPart>> = repo.getPartsByType(PartType.ASSIST_BLADE)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val overBlades: StateFlow<List<BeyPart>> = repo.getPartsByType(PartType.OVER_BLADE)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val lockChips: StateFlow<List<BeyPart>> = repo.getPartsByType(PartType.LOCK_CHIP)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** All ratchet types: Ratchet + Ratchet-Integrated-Bit (Ratchet-Integrated-Blade goes in the blade list) */
    val allRatchets: StateFlow<List<BeyPart>> = combine(
        repo.getPartsByType(PartType.RATCHET),
        repo.getPartsByType(PartType.RATCHET_INTEGRATED_BIT)
    ) { r, rib -> (r + rib).sortedBy { it.name } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bits: StateFlow<List<BeyPart>> = repo.getPartsByType(PartType.BIT)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val myBeys: StateFlow<List<Beyblade>> = repo.getAllBeyblades()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // ── Current selections ─────────────────────────────────────────────────
    private val _selectedBlade       = MutableStateFlow<BeyPart?>(null)
    private val _selectedAssistBlade = MutableStateFlow<BeyPart?>(null)
    private val _selectedOverBlade   = MutableStateFlow<BeyPart?>(null)
    private val _selectedLockChip    = MutableStateFlow<BeyPart?>(null)
    private val _selectedRatchet     = MutableStateFlow<BeyPart?>(null)
    private val _selectedBit         = MutableStateFlow<BeyPart?>(null)

    val selectedBlade:       StateFlow<BeyPart?> = _selectedBlade.asStateFlow()
    val selectedAssistBlade: StateFlow<BeyPart?> = _selectedAssistBlade.asStateFlow()
    val selectedOverBlade:   StateFlow<BeyPart?> = _selectedOverBlade.asStateFlow()
    val selectedLockChip:    StateFlow<BeyPart?> = _selectedLockChip.asStateFlow()
    val selectedRatchet:     StateFlow<BeyPart?> = _selectedRatchet.asStateFlow()
    val selectedBit:         StateFlow<BeyPart?> = _selectedBit.asStateFlow()

    // ── Derived UI visibility ──────────────────────────────────────────────

    /** Show Lock Chip + Assist Blade when Main Blade or Metal Blade is selected */
    val showCxSection: StateFlow<Boolean> = _selectedBlade
        .map { it?.type in setOf(PartType.MAIN_BLADE, PartType.METAL_BLADE) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    /** Show Over Blade only for Metal Blade combos */
    val showOverBlade: StateFlow<Boolean> = _selectedBlade
        .map { it?.type == PartType.METAL_BLADE }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    /** Hide Ratchet spinner when a Ratchet-Integrated-Blade is selected (ratchet is part of the blade) */
    val showRatchet: StateFlow<Boolean> = _selectedBlade
        .map { it?.type != PartType.RATCHET_INTEGRATED_BLADE }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    /** Hide Bit spinner when a Ratchet-Integrated-Bit is selected */
    val showBit: StateFlow<Boolean> = _selectedRatchet
        .map { it?.type != PartType.RATCHET_INTEGRATED_BIT }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    /** Live combo stats */
    val comboStats: StateFlow<ComboStats?> = combine(
        combine(_selectedBlade, _selectedAssistBlade, _selectedOverBlade, _selectedLockChip) {
            blade, assist, over, lc -> PartSelection(blade, assist, over, lc)
        },
        _selectedRatchet,
        _selectedBit
    ) { sel, ratchet, bit -> computeStats(sel, ratchet, bit) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    private fun computeStats(sel: PartSelection, ratchet: BeyPart?, bit: BeyPart?): ComboStats? {
        val blade = sel.blade ?: return null
        val isRib = blade.type == PartType.RATCHET_INTEGRATED_BLADE
        if (!isRib && ratchet == null) return null
        val needBit    = ratchet?.type != PartType.RATCHET_INTEGRATED_BIT
        if (needBit && bit == null) return null
        val effectiveBit = if (needBit) bit else null
        val parts: List<BeyPart> = when (blade.type) {
            PartType.BLADE ->
                listOfNotNull(blade, ratchet, effectiveBit)
            PartType.RATCHET_INTEGRATED_BLADE ->
                listOfNotNull(blade, effectiveBit)  // ratchet stats are inside the blade
            PartType.MAIN_BLADE -> {
                val lc     = sel.lockChip    ?: return null
                val assist = sel.assistBlade ?: return null
                listOfNotNull(blade, ratchet, effectiveBit, assist, lc)
            }
            PartType.METAL_BLADE -> {
                val lc     = sel.lockChip    ?: return null
                val over   = sel.overBlade   ?: return null
                val assist = sel.assistBlade ?: return null
                listOfNotNull(blade, ratchet, effectiveBit, over, assist, lc)
            }
            else -> return null
        }
        return ComboStats(
            attack          = parts.sumOf { it.attack },
            defense         = parts.sumOf { it.defense },
            stamina         = parts.sumOf { it.stamina },
            balance         = parts.sumOf { it.balance },
            burstResistance = parts.sumOf { it.burstResistance },
            weight          = parts.map { it.weight }.sum()
        )
    }

    // ── Actions ────────────────────────────────────────────────────────────
    fun selectBlade(p: BeyPart) {
        _selectedBlade.value = p
        // Clear any stale ratchet selection when blade integrates the ratchet
        if (p.type == PartType.RATCHET_INTEGRATED_BLADE) _selectedRatchet.value = null
    }
    fun selectAssistBlade(p: BeyPart) { _selectedAssistBlade.value = p }
    fun selectOverBlade(p: BeyPart)   { _selectedOverBlade.value = p }
    fun selectLockChip(p: BeyPart)    { _selectedLockChip.value = p }
    fun selectRatchet(p: BeyPart)     { _selectedRatchet.value = p }
    fun selectBit(p: BeyPart)         { _selectedBit.value = p }

    /** Builds a suggested combo name from the currently selected parts. */
    fun suggestComboName(): String {
        val blade = _selectedBlade.value ?: return ""
        // Strip trailing "(abbr)" from part names for a clean default
        fun BeyPart.short() = name.replace(Regex("""\s*\([^)]+\)\s*$"""), "").trim()
        val ratchet = _selectedRatchet.value
        val bit     = _selectedBit.value
        return when (blade.type) {
            PartType.BLADE, PartType.RATCHET_INTEGRATED_BLADE -> {
                // If ratchet is a RIB (Ratchet-Integrated-Bit), there is no separate bit
                val needBit = ratchet?.type != PartType.RATCHET_INTEGRATED_BIT
                listOfNotNull(blade, ratchet, if (needBit) bit else null).joinToString(" ") { it.short() }
            }
            PartType.MAIN_BLADE -> {
                val lc     = _selectedLockChip.value
                val assist = _selectedAssistBlade.value
                listOfNotNull(lc, blade, assist, ratchet, bit).joinToString(" ") { it.short() }
            }
            PartType.METAL_BLADE -> {
                val lc     = _selectedLockChip.value
                val over   = _selectedOverBlade.value
                val assist = _selectedAssistBlade.value
                listOfNotNull(lc, blade, over, assist, ratchet, bit).joinToString(" ") { it.short() }
            }
            else -> blade.short()
        }
    }

    fun saveCombo(name: String) = viewModelScope.launch {
        val blade   = _selectedBlade.value   ?: return@launch
        val isRib   = blade.type == PartType.RATCHET_INTEGRATED_BLADE
        val ratchet = if (!isRib) _selectedRatchet.value ?: return@launch else null
        val needBit = ratchet?.type != PartType.RATCHET_INTEGRATED_BIT
        val bit     = if (needBit) _selectedBit.value ?: return@launch else null
        val isCx    = blade.type in setOf(PartType.MAIN_BLADE, PartType.METAL_BLADE)
        val lockChip    = if (isCx) _selectedLockChip.value    ?: return@launch else null
        val assistBlade = if (isCx) _selectedAssistBlade.value ?: return@launch else null
        val overBlade   = if (blade.type == PartType.METAL_BLADE) _selectedOverBlade.value ?: return@launch else null
        val bey = repo.buildBeyblade(name, blade, ratchet, bit, isCx, assistBlade, lockChip, overBlade)
        repo.saveBey(bey)
    }

    fun updateCombo(
        id: Long, name: String, blade: BeyPart, ratchet: BeyPart?, bit: BeyPart?,
        assistBlade: BeyPart?, lockChip: BeyPart?, overBlade: BeyPart?
    ) = viewModelScope.launch {
        val isCx = blade.type in setOf(PartType.MAIN_BLADE, PartType.METAL_BLADE)
        val bey = repo.buildBeyblade(name, blade, ratchet, bit, isCx, assistBlade, lockChip, overBlade)
        repo.saveBey(bey.copy(id = id))
    }

    /** Public overload so the edit dialog can compute live stats without touching ViewModel state. */
    fun computeStatsForParts(
        blade: BeyPart?, ratchet: BeyPart?, bit: BeyPart?,
        assistBlade: BeyPart?, lockChip: BeyPart?, overBlade: BeyPart?
    ): ComboStats? = computeStats(PartSelection(blade, assistBlade, overBlade, lockChip), ratchet, bit)

    fun deleteBey(bey: Beyblade) = viewModelScope.launch { repo.deleteBey(bey) }
}

data class ComboStats(
    val attack: Int,
    val defense: Int,
    val stamina: Int,
    val balance: Int,
    val burstResistance: Int,
    val weight: Float,
)
