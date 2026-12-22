package com.gestionu.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gestionu.app.data.EtudiantRepository
import com.gestionu.app.model.Etudiant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DetailState {
    data object Loading : DetailState
    data class Loaded(val etudiant: Etudiant) : DetailState
    data class Error(val message: String) : DetailState
}

class DetailViewModel(repository: EtudiantRepository, id: Int) : ViewModel() {
    private val _state = MutableStateFlow<DetailState>(DetailState.Loading)
    val state: StateFlow<DetailState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                _state.value = DetailState.Loaded(repository.obtenir(id))
            } catch (exception: Exception) {
                _state.value = DetailState.Error(
                    exception.message ?: "Impossible de charger cet étudiant."
                )
            }
        }
    }
}
