package com.beybladeX.app.ui.builder

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.beybladeX.app.data.BeyPart
import com.beybladeX.app.data.Beyblade
import com.beybladeX.app.data.BeyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BeyDetailViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = BeyRepository(app)

    data class ComboDetail(
        val bey: Beyblade,
        /** Ordered list of (label, part) for each slot present in the combo. */
        val parts: List<Pair<String, BeyPart?>>
    )

    private val _detail = MutableStateFlow<ComboDetail?>(null)
    val detail: StateFlow<ComboDetail?> = _detail.asStateFlow()

    fun load(beyId: Long) = viewModelScope.launch {
        val bey = repo.getBeyById(beyId) ?: return@launch
        val parts = buildList {
            bey.lockChipId?.let    { add("Lock Chip"    to repo.getPartById(it)) }
            add(                      "Blade"            to repo.getPartById(bey.bladeId))
            bey.overBladeId?.let   { add("Over Blade"   to repo.getPartById(it)) }
            bey.assistBladeId?.let { add("Assist Blade" to repo.getPartById(it)) }
            bey.ratchetId?.let     { add("Ratchet"      to repo.getPartById(it)) }
            bey.bitId?.let         { add("Bit"          to repo.getPartById(it)) }
        }
        _detail.value = ComboDetail(bey, parts)
    }
}
