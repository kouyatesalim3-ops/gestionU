package com.gestionu.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.gestionu.app.data.ApiClient
import com.gestionu.app.data.LocalAuthRepository
import com.gestionu.app.ui.screens.DetailScreen
import com.gestionu.app.ui.screens.HomeScreen
import com.gestionu.app.ui.screens.LoginScreen
import com.gestionu.app.ui.screens.RegisterScreen
import com.gestionu.app.ui.screens.SearchScreen
import com.gestionu.app.ui.theme.GestionUTheme

private data class Tab(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

private val tabs = listOf(
    Tab("home", "Accueil", Icons.Default.Home),
    Tab("search", "Recherche", Icons.Default.Search),
    Tab("login", "Connexion", Icons.AutoMirrored.Filled.Login),
    Tab("register", "Inscription", Icons.Default.PersonAdd)
)

@Composable
fun GestionUApp() {
    GestionUTheme {
        val navController = rememberNavController()
        val entry by navController.currentBackStackEntryAsState()
        val route = entry?.destination?.route
        Scaffold(
            bottomBar = {
                if (route != null && route != "detail/{studentId}") {
                    NavigationBar {
                        tabs.forEach { tab ->
                            NavigationBarItem(
                                selected = route == tab.route,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo("home") { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = { Icon(tab.icon, contentDescription = tab.label) },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }
            }
        ) { padding ->
            NavHost(
                navController = navController,
                startDestination = "home",
                modifier = androidx.compose.ui.Modifier.padding(padding)
            ) {
                composable("home") {
                    HomeScreen(
                        onSearch = { navController.navigate("search") },
                        onLogin = { navController.navigate("login") }
                    )
                }
                composable("search") {
                    SearchScreen(
                        repository = ApiClient.etudiantRepository,
                        onStudentClick = { navController.navigate("detail/${it}") }
                    )
                }
                composable("login") { LoginScreen(LocalAuthRepository()) { navController.navigate("register") } }
                composable("register") { RegisterScreen(LocalAuthRepository()) { navController.navigate("login") } }
                composable(
                    route = "detail/{studentId}",
                    arguments = listOf(navArgument("studentId") { type = NavType.IntType })
                ) { backStackEntry ->
                    DetailScreen(
                        repository = ApiClient.etudiantRepository,
                        studentId = backStackEntry.arguments?.getInt("studentId") ?: 0,
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
