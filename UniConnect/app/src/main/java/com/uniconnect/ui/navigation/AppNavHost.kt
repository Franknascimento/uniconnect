package com.uniconnect.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.uniconnect.ui.layout.MainLayout
import com.uniconnect.ui.screens.AgendaScreen
import com.uniconnect.ui.screens.CreateGroupScreen
import com.uniconnect.ui.screens.DashboardScreen
import com.uniconnect.ui.screens.FocusScreen
import com.uniconnect.ui.screens.GroupChatScreen
import com.uniconnect.ui.screens.GroupsScreen
import com.uniconnect.ui.screens.JoinGroupScreen
import com.uniconnect.ui.screens.LibraryScreen
import com.uniconnect.ui.screens.NotesScreen
import com.uniconnect.ui.screens.ProfileScreen

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Profile : Screen("profile")
    object Groups : Screen("groups")
    object CreateGroup : Screen("create_group")
    object JoinGroup : Screen("join_group")
    object GroupChat : Screen("group_chat/{groupId}") {
        fun createRoute(groupId: String) = "group_chat/$groupId"
    }
    object Agenda : Screen("agenda")
    object Notes : Screen("notes")
    object Focus : Screen("focus")
    object Library : Screen("library")
}

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Dashboard.route) {
        composable(Screen.Dashboard.route) {
            MainLayout(navController) { paddingModifier ->
                DashboardScreen(navController, paddingModifier)
            }
        }
        composable(Screen.Profile.route) {
            MainLayout(navController) { paddingModifier ->
                ProfileScreen(navController, paddingModifier)
            }
        }
        composable(Screen.Groups.route) {
            MainLayout(navController) { paddingModifier ->
                GroupsScreen(navController, paddingModifier)
            }
        }
        composable(Screen.CreateGroup.route) {
            MainLayout(navController) { paddingModifier ->
                CreateGroupScreen(navController, paddingModifier)
            }
        }
        composable(Screen.JoinGroup.route) {
            MainLayout(navController) { paddingModifier ->
                JoinGroupScreen(navController, paddingModifier)
            }
        }
        composable(Screen.GroupChat.route) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getString("groupId") ?: "default"
            MainLayout(navController) { paddingModifier ->
                GroupChatScreen(navController, groupId, paddingModifier)
            }
        }
        composable(Screen.Agenda.route) {
            MainLayout(navController) { paddingModifier ->
                AgendaScreen(navController, paddingModifier)
            }
        }
        composable(Screen.Notes.route) {
            MainLayout(navController) { paddingModifier ->
                NotesScreen(navController, paddingModifier)
            }
        }
        composable(Screen.Focus.route) {
            MainLayout(navController) { paddingModifier ->
                FocusScreen(navController, paddingModifier)
            }
        }
        composable(Screen.Library.route) {
            MainLayout(navController) { paddingModifier ->
                LibraryScreen(navController, paddingModifier)
            }
        }
    }
}
