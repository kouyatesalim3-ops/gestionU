package com.gestionu.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gestionu.app.data.AuthRepository
import com.gestionu.app.ui.components.AppButton
import com.gestionu.app.ui.components.AppTextField
import com.gestionu.app.ui.components.AppTopBar
import com.gestionu.app.ui.viewmodel.AuthFormState
import com.gestionu.app.ui.viewmodel.LoginViewModel
import com.gestionu.app.ui.viewmodel.RegisterViewModel
import com.gestionu.app.ui.viewmodel.ViewModelFactory

@Composable
fun LoginScreen(repository: AuthRepository, onRegister: () -> Unit) {
    val vm: LoginViewModel = viewModel(factory = ViewModelFactory { LoginViewModel(repository) })
    val state by vm.state.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize()) {
        AppTopBar("Connexion")
        Column(
            Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AppTextField(
                value = state.email,
                onValueChange = { value -> vm.update { it.copy(email = value) } },
                label = "Email",
                errorMessage = state.errors["email"],
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )
            AppTextField(
                value = state.password,
                onValueChange = { value -> vm.update { it.copy(password = value) } },
                label = "Mot de passe",
                errorMessage = state.errors["password"],
                visualTransformation = PasswordVisualTransformation()
            )
            AppButton("Se connecter", vm::submit, enabled = !state.loading)
            state.message?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
            TextButton(onClick = onRegister) { Text("Créer un compte") }
        }
    }
}

@Composable
fun RegisterScreen(repository: AuthRepository, onLogin: () -> Unit) {
    val vm: RegisterViewModel = viewModel(factory = ViewModelFactory { RegisterViewModel(repository) })
    val state by vm.state.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize()) {
        AppTopBar("Inscription")
        Column(
            Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AppTextField(
                state.lastName, { value -> vm.update { it.copy(lastName = value) } },
                "Nom", errorMessage = state.errors["lastName"]
            )
            AppTextField(
                state.firstName, { value -> vm.update { it.copy(firstName = value) } },
                "Prénom", errorMessage = state.errors["firstName"]
            )
            AppTextField(
                state.email, { value -> vm.update { it.copy(email = value) } },
                "Email", errorMessage = state.errors["email"],
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )
            AppTextField(
                state.password, { value -> vm.update { it.copy(password = value) } },
                "Mot de passe", errorMessage = state.errors["password"],
                visualTransformation = PasswordVisualTransformation()
            )
            AppTextField(
                state.confirmPassword, { value -> vm.update { it.copy(confirmPassword = value) } },
                "Confirmer le mot de passe", errorMessage = state.errors["confirmPassword"],
                visualTransformation = PasswordVisualTransformation()
            )
            AppButton("S'inscrire", vm::submit, enabled = !state.loading)
            state.message?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
            TextButton(onClick = onLogin) { Text("Déjà inscrit ? Se connecter") }
        }
    }
}
