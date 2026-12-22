package com.gestionu.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gestionu.app.data.EtudiantRepository
import com.gestionu.app.ui.components.AppTextField
import com.gestionu.app.ui.components.AppTopBar
import com.gestionu.app.ui.components.StudentCard
import com.gestionu.app.ui.viewmodel.SearchState
import com.gestionu.app.ui.viewmodel.SearchViewModel
import com.gestionu.app.ui.viewmodel.ViewModelFactory

@Composable
fun SearchScreen(repository: EtudiantRepository, onStudentClick: (Int) -> Unit) {
    val vm: SearchViewModel = viewModel(factory = ViewModelFactory { SearchViewModel(repository) })
    val query by vm.query.collectAsStateWithLifecycle()
    val state by vm.state.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize()) {
        AppTopBar("Recherche")
        AppTextField(
            value = query,
            onValueChange = vm::onQueryChange,
            label = "Rechercher par nom, matricule ou filière",
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )
        when (val current = state) {
            SearchState.Loading -> Column(
                Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) { CircularProgressIndicator() }
            is SearchState.Error -> Text(
                current.message,
                modifier = Modifier.padding(24.dp),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge
            )
            is SearchState.Results -> if (current.etudiants.isEmpty()) {
                Text(
                    "Aucun étudiant trouvé.",
                    modifier = Modifier.padding(24.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(current.etudiants, key = { it.id }) { etudiant ->
                        StudentCard(etudiant) { onStudentClick(etudiant.id) }
                    }
                }
            }
        }
    }
}
