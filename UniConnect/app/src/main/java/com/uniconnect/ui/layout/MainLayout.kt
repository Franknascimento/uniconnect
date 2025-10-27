package com.uniconnect.ui.layout

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Note
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.uniconnect.ui.navigation.Screen

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Dashboard : BottomNavItem(Screen.Dashboard.route, Icons.Filled.Home, "Início")
    object Groups : BottomNavItem(Screen.Groups.route, Icons.Filled.Group, "Grupos")
    object Agenda : BottomNavItem(Screen.Agenda.route, Icons.Filled.DateRange, "Agenda")
    object Notes : BottomNavItem(Screen.Notes.route, Icons.Filled.Note, "Notas")
    object Focus : BottomNavItem(Screen.Focus.route, Icons.Filled.Timer, "Foco")
    object Library : BottomNavItem(Screen.Library.route, Icons.Filled.LibraryBooks, "Biblioteca")
}

val items = listOf(
    BottomNavItem.Dashboard,
    BottomNavItem.Groups,
    BottomNavItem.Agenda,
    BottomNavItem.Notes,
    BottomNavItem.Focus,
    BottomNavItem.Library
)

@Composable
fun MainLayout(navController: NavHostController, content: @Composable (Modifier) -> Unit) {
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                // Evita a construção de uma pilha grande de destinos na pilha de retorno
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                // Evita múltiplas cópias do mesmo destino quando
                                // re-selecionando o mesmo item
                                launchSingleTop = true
                                // Restaura o estado ao re-selecionar
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        content(Modifier.padding(innerPadding))
    }
}
