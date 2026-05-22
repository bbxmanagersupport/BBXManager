package com.beybladeX.app.ui.catalog

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.beybladeX.app.data.BeyPart
import com.beybladeX.app.data.BeyRepository
import kotlinx.coroutines.launch

class PartDetailViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = BeyRepository(app)
    private val _part = MutableLiveData<BeyPart?>()
    val part: LiveData<BeyPart?> = _part

    fun load(id: String) = viewModelScope.launch {
        _part.postValue(repo.getPartById(id))
    }
}
