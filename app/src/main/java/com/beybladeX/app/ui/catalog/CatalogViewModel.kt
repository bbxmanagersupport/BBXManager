package com.beybladeX.app.ui.catalog

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.beybladeX.app.data.BeyPart
import com.beybladeX.app.data.BeyRepository
import com.beybladeX.app.data.PartType
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class SyncState {
    object Idle : SyncState()
    object Loading : SyncState()
    object NoChanges : SyncState()
    data class Error(val message: String) : SyncState()
}

class CatalogViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = BeyRepository(app)

    private val _lineFilt = MutableStateFlow<String?>(null)
    val lineFilt: StateFlow<String?> = _lineFilt.asStateFlow()

    private val _typeFilt = MutableStateFlow<PartType?>(null)
    val typeFilt: StateFlow<PartType?> = _typeFilt.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    private val _syncState = MutableStateFlow<SyncState>(SyncState.Idle)
    val syncState: StateFlow<SyncState> = _syncState.asStateFlow()

    val parts: StateFlow<List<BeyPart>> = combine(_lineFilt, _typeFilt, _searchQuery) { line, type, query ->
            Triple(line, type, query)
        }
        .flatMapLatest { (line, type, query) ->
            repo.getAllParts().map { all ->
                // Normalized query: strip non-alphanumeric chars and lowercase
                // so "trex" matches "T. Rex", "beattyranno" matches "Beat Tyranno", etc.
                val qNorm = query.replace(Regex("[^a-zA-Z0-9]"), "").lowercase()
                fun String.matchesQuery() =
                    contains(query, ignoreCase = true) ||
                    (qNorm.isNotBlank() && replace(Regex("[^a-zA-Z0-9]"), "").lowercase().contains(qNorm))
                all.filter { part ->
                    (line == null || line in (part.system ?: "")) &&
                    (type == null || part.type == type) &&
                    (query.isBlank() ||
                        part.name.matchesQuery() ||
                        part.aliases?.split(",")?.any { it.trim().matchesQuery() } == true)
                }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** PartTypes that have at least one part in the current line filter */
    val availableTypes: StateFlow<Set<PartType>> = _lineFilt
        .flatMapLatest { line ->
            repo.getAllParts().map { all ->
                (if (line == null) all else all.filter { line in (it.system ?: "") })
                    .map { it.type }.toSet()
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val ownedIds: StateFlow<Set<String>> = repo.getOwnedIds()
        .map { it.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    init {
        // Load initial local data so the app is not empty
        viewModelScope.launch {
            repo.loadInitialCatalog()

            // Re-sync if version changed or no images; after 24h only if wiki actually changed
            if (repo.needsResync() || !repo.getAllParts().first().any { it.imageUrl != null }
                    || (repo.needsDailyResync() && repo.hasRemoteChanges())) {
                loadFromWiki()
            }
        }
    }

    fun loadFromWiki() = viewModelScope.launch {
        if (_syncState.value == SyncState.Loading) return@launch
        _syncState.value = SyncState.Loading
        try {
            repo.loadCatalogFromWiki()
            _syncState.value = SyncState.Idle
        } catch (e: Exception) {
            _syncState.value = SyncState.Error(e.message ?: "Errore di rete")
        }
    }

    fun refreshFromWiki() = viewModelScope.launch {
        if (_syncState.value == SyncState.Loading) return@launch
        _syncState.value = SyncState.Loading
        try {
            if (!repo.hasRemoteChanges()) {
                _syncState.value = SyncState.NoChanges
                return@launch
            }
            repo.refreshCatalogFromWiki()
            _syncState.value = SyncState.Idle
        } catch (e: Exception) {
            _syncState.value = SyncState.Error(e.message ?: "Errore di rete")
        }
    }

    fun resetState() { _syncState.value = SyncState.Idle }

    fun setLineFilter(line: String?) { _lineFilt.value = line; _typeFilt.value = null; _searchQuery.value = "" }
    fun setTypeFilter(type: PartType?) { _typeFilt.value = type }
    fun setSearch(q: String) { _searchQuery.value = q }

    fun toggleOwned(partId: String) = viewModelScope.launch {
        if (ownedIds.value.contains(partId)) repo.removeOwnedPart(partId)
        else repo.addOwnedPart(partId)
    }
}
