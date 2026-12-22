package com.gestionu.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gestionu.app.data.EtudiantRepository
import com.gestionu.app.ui.components.AppTopBar
import com.gestionu.app.ui.components.DetailRow
import com.gestionu.app.ui.viewmodel.DetailState
import com.gestionu.app.ui.viewmodel.DetailViewModel
import com.gestionu.app.ui.viewmodel.ViewModelFactory

@Composable
fun DetailScreen(repository: EtudiantRepository, studentId: Int, onBack: () -> Unit) {
    val vm: DetailViewModel = viewModel(
        key = "student-$studentId",
        factory = ViewModelFactory { DetailViewModel(repository, studentId) }
    )
    val state by vm.state.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize()) {
        AppTopBar("Détail étudiant", onBack)
        when (val current = state) {
            DetailState.Loading -> Column(
                Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) { CircularProgressIndicator() }
            is DetailState.Error -> Text(
                current.message,
                modifier = Modifier.padding(24.dp),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge
            )
            is DetailState.Loaded -> {
                val etudiant = current.etudiant
                Column(Modifier.padding(24.dp)) {
                    Text(
                        listOfNotNull(etudiant.prenom, etudiant.nom).joinToString(" "),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    DetailRow("Matricule", etudiant.matricule)
                    DetailRow("Nom", etudiant.nom)
                    DetailRow("Prénom", etudiant.prenom)
                    DetailRow("Email", etudiant.email)
                    DetailRow("Téléphone", etudiant.telephone)
                    DetailRow("Date de naissance", etudiant.dateNaissance)
                    DetailRow("Filière", etudiant.filiere?.nom)
                }
            }
        }
    }
}
