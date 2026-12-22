package com.gestionu.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gestionu.app.data.EtudiantRepository
import com.gestionu.app.model.Etudiant
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface SearchState {
    data object Loading : SearchState
    data class Results(val etudiants: List<Etudiant>) : SearchState
    data class Error(val message: String) : SearchState
}

class SearchViewModel(private val repository: EtudiantRepository) : ViewModel() {
    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()
    private val _state = MutableStateFlow<SearchState>(SearchState.Loading)
    val state: StateFlow<SearchState> = _state.asStateFlow()
    private var searchJob: Job? = null

    init {
        rechercher("")
    }

    fun onQueryChange(value: String) {
        _query.value = value
        rechercher(value)
    }

    private fun rechercher(query: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            if (query.isNotBlank()) delay(300)
            _state.value = SearchState.Loading
            try {
                _state.value = SearchState.Results(repository.rechercher(query))
            } catch (exception: Exception) {
                _state.value = SearchState.Error(
                    exception.message ?: "Impossible de charger les étudiants."
                )
            }
        }
    }
}
