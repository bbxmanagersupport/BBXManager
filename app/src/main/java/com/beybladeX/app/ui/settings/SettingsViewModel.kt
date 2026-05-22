package com.beybladeX.app.ui.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.beybladeX.app.data.BeyRepository
import com.beybladeX.app.ui.catalog.SyncState
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class SettingsViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = BeyRepository(app)

    private val _syncState = MutableStateFlow<SyncState>(SyncState.Idle)
    val syncState: StateFlow<SyncState> = _syncState.asStateFlow()

    /** Bypasses the hasRemoteChanges() check and forces a full re-sync. */
    fun forceRefresh() = viewModelScope.launch {
        if (_syncState.value == SyncState.Loading) return@launch
        _syncState.value = SyncState.Loading
        try {
            repo.refreshCatalogFromWiki()
            _syncState.value = SyncState.Idle
        } catch (e: Exception) {
            _syncState.value = SyncState.Error(e.message ?: "Errore di rete")
        }
    }

    fun resetState() { _syncState.value = SyncState.Idle }
}
