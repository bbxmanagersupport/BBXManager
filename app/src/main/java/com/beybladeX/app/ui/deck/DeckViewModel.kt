package com.beybladeX.app.ui.deck

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.beybladeX.app.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class DeckViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = BeyRepository(app)

    data class DeckDetail(
        val deck: Deck,
        val bey1: Beyblade,
        val bey2: Beyblade,
        val bey3: Beyblade
    ) {
        val totalAttack: Int get() = bey1.totalAttack + bey2.totalAttack + bey3.totalAttack
        val totalDefense: Int get() = bey1.totalDefense + bey2.totalDefense + bey3.totalDefense
        val totalStamina: Int get() = bey1.totalStamina + bey2.totalStamina + bey3.totalStamina
        val totalBalance: Int get() = bey1.totalBalance + bey2.totalBalance + bey3.totalBalance
        val totalBurstResistance: Int get() = bey1.totalBurstResistance + bey2.totalBurstResistance + bey3.totalBurstResistance
        val totalWeight: Float get() = bey1.totalWeight + bey2.totalWeight + bey3.totalWeight
    }

    val myBeys: StateFlow<List<Beyblade>> = repo.getAllBeyblades()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allDecks: StateFlow<List<DeckDetail>> = combine(myBeys, repo.getAllDecks()) { beys, decks ->
        val beyMap = beys.associateBy { it.id }
        decks.mapNotNull { deck ->
            val b1 = beyMap[deck.bey1Id] ?: return@mapNotNull null
            val b2 = beyMap[deck.bey2Id] ?: return@mapNotNull null
            val b3 = beyMap[deck.bey3Id] ?: return@mapNotNull null
            DeckDetail(deck, b1, b2, b3)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun validateDeck(b1: Beyblade, b2: Beyblade, b3: Beyblade): Set<String> {
        fun parts(b: Beyblade) = setOfNotNull(b.bladeId, b.ratchetId, b.bitId, b.lockChipId, b.assistBladeId, b.overBladeId)
        val allParts = mutableListOf<String>()
        listOf(b1, b2, b3).forEach { allParts += parts(it) }
        return allParts.groupBy { it }.filter { it.value.size > 1 }.keys.toSet()
    }

    fun saveDeck(name: String, bey1Id: Long, bey2Id: Long, bey3Id: Long) =
        viewModelScope.launch { repo.saveDeck(Deck(name = name, bey1Id = bey1Id, bey2Id = bey2Id, bey3Id = bey3Id)) }

    fun updateDeck(id: Long, name: String, bey1Id: Long, bey2Id: Long, bey3Id: Long) =
        viewModelScope.launch { repo.saveDeck(Deck(id = id, name = name, bey1Id = bey1Id, bey2Id = bey2Id, bey3Id = bey3Id)) }

    fun deleteDeck(deck: Deck) = viewModelScope.launch { repo.deleteDeck(deck) }
}
