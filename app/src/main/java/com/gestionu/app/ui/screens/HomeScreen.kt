package com.gestionu.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gestionu.app.ui.components.AppButton
import com.gestionu.app.ui.components.AppTopBar

@Composable
fun HomeScreen(onSearch: () -> Unit, onLogin: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        AppTopBar("gestionU")
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Bienvenue sur gestionU", style = MaterialTheme.typography.headlineMedium)
            Text(
                "La plateforme de gestion et de consultation des informations universitaires.",
                style = MaterialTheme.typography.bodyLarge
            )
            AppButton("Rechercher un étudiant", onSearch)
            AppButton("Se connecter", onLogin)
        }
    }
}
