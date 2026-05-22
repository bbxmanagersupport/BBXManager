package com.beybladeX.app.ui.myparts

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.beybladeX.app.data.BeyRepository
import com.beybladeX.app.data.OwnedPartDetail
import com.beybladeX.app.data.PartType
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MyPartsViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = BeyRepository(app)

    private val _filter = MutableStateFlow<PartType?>(null)
    val typeFilt: StateFlow<PartType?> = _filter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    val ownedParts: StateFlow<List<OwnedPartDetail>> = combine(_filter, _searchQuery) { type, query -> type to query }
        .flatMapLatest { (type, query) ->
            repo.getOwnedParts().map { list ->
                list.filter { part ->
                    (type == null || part.type == type) &&
                    (query.isBlank() || part.name.contains(query, ignoreCase = true))
                }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalCatalogCount: StateFlow<Int> = _filter
        .flatMapLatest { type ->
            repo.getAllParts().map { all ->
                if (type == null) all.size else all.count { it.type == type }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val availableTypes: StateFlow<Set<PartType>> = repo.getOwnedParts()
        .map { list -> list.map { it.type }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    fun setFilter(type: PartType?) { _filter.value = type }
    fun setSearch(q: String) { _searchQuery.value = q }

    fun remove(partId: String) = viewModelScope.launch { repo.removeOwnedPart(partId) }
    fun add(partId: String)    = viewModelScope.launch { repo.addOwnedPart(partId) }
    fun delete(partId: String) = viewModelScope.launch { repo.deleteOwnedPart(partId) }
}
