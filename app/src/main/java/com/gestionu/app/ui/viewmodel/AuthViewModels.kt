package com.gestionu.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gestionu.app.data.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthFormState(
    val email: String = "",
    val password: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val confirmPassword: String = "",
    val errors: Map<String, String> = emptyMap(),
    val message: String? = null,
    val loading: Boolean = false
)

class LoginViewModel(private val repository: AuthRepository) : ViewModel() {
    private val _state = MutableStateFlow(AuthFormState())
    val state: StateFlow<AuthFormState> = _state.asStateFlow()

    fun update(transform: (AuthFormState) -> AuthFormState) {
        _state.value = transform(_state.value).copy(errors = emptyMap(), message = null)
    }

    fun submit() {
        val current = _state.value
        val errors = buildMap {
            if (!current.email.isValidEmail()) put("email", "Saisissez une adresse email valide.")
            if (current.password.isBlank()) put("password", "Le mot de passe est obligatoire.")
        }
        if (errors.isNotEmpty()) {
            _state.value = current.copy(errors = errors, message = null)
            return
        }
        viewModelScope.launch {
            _state.value = current.copy(loading = true, message = null)
            val result = repository.seConnecter(current.email, current.password)
            _state.value = _state.value.copy(loading = false, message = result.message)
        }
    }
}

class RegisterViewModel(private val repository: AuthRepository) : ViewModel() {
    private val _state = MutableStateFlow(AuthFormState())
    val state: StateFlow<AuthFormState> = _state.asStateFlow()

    fun update(transform: (AuthFormState) -> AuthFormState) {
        _state.value = transform(_state.value).copy(errors = emptyMap(), message = null)
    }

    fun submit() {
        val current = _state.value
        val errors = buildMap {
            if (current.lastName.isBlank()) put("lastName", "Le nom est obligatoire.")
            if (current.firstName.isBlank()) put("firstName", "Le prénom est obligatoire.")
            if (!current.email.isValidEmail()) put("email", "Saisissez une adresse email valide.")
            if (current.password.length < 8) put("password", "Minimum 8 caractères.")
            if (current.confirmPassword != current.password) {
                put("confirmPassword", "Les mots de passe ne correspondent pas.")
            }
        }
        if (errors.isNotEmpty()) {
            _state.value = current.copy(errors = errors, message = null)
            return
        }
        viewModelScope.launch {
            _state.value = current.copy(loading = true, message = null)
            val result = repository.inscrire(current.lastName, current.firstName, current.email, current.password)
            _state.value = _state.value.copy(loading = false, message = result.message)
        }
    }
}

private fun String.isValidEmail(): Boolean =
    isNotBlank() && android.util.Patterns.EMAIL_ADDRESS.matcher(this).matches()
