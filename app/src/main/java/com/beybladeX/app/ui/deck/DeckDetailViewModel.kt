package com.beybladeX.app.ui.deck

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.beybladeX.app.data.BeyPart
import com.beybladeX.app.data.Beyblade
import com.beybladeX.app.data.BeyRepository
import com.beybladeX.app.data.Deck
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DeckDetailViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = BeyRepository(app)

    data class BeyDetail(
        val bey: Beyblade,
        val parts: List<Pair<String, BeyPart?>>
    )

    data class DeckDetailData(
        val deck: Deck,
        val combo1: BeyDetail,
        val combo2: BeyDetail,
        val combo3: BeyDetail
    ) {
        val totalAttack: Int get() = combo1.bey.totalAttack + combo2.bey.totalAttack + combo3.bey.totalAttack
        val totalDefense: Int get() = combo1.bey.totalDefense + combo2.bey.totalDefense + combo3.bey.totalDefense
        val totalStamina: Int get() = combo1.bey.totalStamina + combo2.bey.totalStamina + combo3.bey.totalStamina
        val totalBalance: Int get() = combo1.bey.totalBalance + combo2.bey.totalBalance + combo3.bey.totalBalance
        val totalBurstResistance: Int get() = combo1.bey.totalBurstResistance + combo2.bey.totalBurstResistance + combo3.bey.totalBurstResistance
        val totalWeight: Float get() = combo1.bey.totalWeight + combo2.bey.totalWeight + combo3.bey.totalWeight
    }

    private val _detail = MutableStateFlow<DeckDetailData?>(null)
    val detail: StateFlow<DeckDetailData?> = _detail.asStateFlow()

    fun load(deckId: Long) = viewModelScope.launch {
        val deck = repo.getDeckById(deckId) ?: return@launch
        val b1 = repo.getBeyById(deck.bey1Id) ?: return@launch
        val b2 = repo.getBeyById(deck.bey2Id) ?: return@launch
        val b3 = repo.getBeyById(deck.bey3Id) ?: return@launch
        _detail.value = DeckDetailData(deck, loadBeyDetail(b1), loadBeyDetail(b2), loadBeyDetail(b3))
    }

    private suspend fun loadBeyDetail(bey: Beyblade): BeyDetail {
        val parts = buildList {
            bey.lockChipId?.let    { add("Lock Chip"    to repo.getPartById(it)) }
            add(                      "Blade"            to repo.getPartById(bey.bladeId))
            bey.overBladeId?.let   { add("Over Blade"   to repo.getPartById(it)) }
            bey.assistBladeId?.let { add("Assist Blade" to repo.getPartById(it)) }
            bey.ratchetId?.let     { add("Ratchet"      to repo.getPartById(it)) }
            bey.bitId?.let         { add("Bit"          to repo.getPartById(it)) }
        }
        return BeyDetail(bey, parts)
    }
}
