package com.uniconnect.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.uniconnect.ui.components.library.ResourceCard
import com.uniconnect.ui.viewmodel.LibraryViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.uniconnect.ui.components.notes.NoteCard
import com.uniconnect.ui.viewmodel.NotesViewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.uniconnect.ui.components.dashboard.GroupCard
import com.uniconnect.ui.components.dashboard.QuickStats
import com.uniconnect.ui.components.dashboard.StatItem
import com.uniconnect.ui.components.dashboard.UpcomingTasks
import com.uniconnect.ui.navigation.Screen
import com.uniconnect.ui.viewmodel.DashboardViewModel
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

// pages/Dashboard.js
@Composable
fun DashboardScreen(navController: NavHostController, modifier: Modifier) {
    val viewModel: DashboardViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isLoading) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item {
                Text(
                    text = "Bem-vindo(a), ${viewModel.repository.getCurrentUser().name.split(" ")[0]}!",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                QuickStats(
                    stats = uiState.stats.map { StatItem(it.first, it.second) },
                    modifier = Modifier.fillParentMaxWidth()
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                UpcomingTasks(
                    tasks = uiState.upcomingTasks,
                    onTaskCheck = viewModel::toggleTaskCompletion,
                    modifier = Modifier.fillParentMaxWidth()
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                Text(
                    text = "Seus Grupos Recentes",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(uiState.recentGroups) { group ->
                GroupCard(group = group, onClick = {
                    navController.navigate(Screen.GroupChat.createRoute(group.id))
                })
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

// pages/Profile.js
@Composable
fun ProfileScreen(navController: NavHostController, modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Profile Screen (Em construção)")
    }
}

// pages/Groups.js
@Composable
fun GroupsScreen(navController: NavHostController, modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Groups Screen (Em construção)")
    }
}

// pages/CreateGroup.js
@Composable
fun CreateGroupScreen(navController: NavHostController, modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("CreateGroup Screen (Em construção)")
    }
}

// pages/JoinGroup.js
@Composable
fun JoinGroupScreen(navController: NavHostController, modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("JoinGroup Screen (Em construção)")
    }
}

// pages/GroupChat.js
@Composable
fun GroupChatScreen(navController: NavHostController, groupId: String, modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("GroupChat Screen for Group ID: $groupId (Em construção)")
    }
}

// pages/Agenda.js
@Composable
fun AgendaScreen(navController: NavHostController, modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Agenda Screen (Em construção)")
    }
}

// pages/Notes.js
@Composable
fun NotesScreen(navController: NavHostController, modifier: Modifier) {
    val viewModel: NotesViewModel = viewModel()
    val notes by viewModel.notes.collectAsState()

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Minhas Anotações",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { /* Navegar para o NoteEditor */ }) {
            Text("Nova Anotação")
        }
        Spacer(modifier = Modifier.height(16.dp))

        if (notes.isEmpty()) {
            EmptyState(message = "Você ainda não tem anotações.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(notes) { note ->
                    NoteCard(note = note, onClick = { /* Navegar para o NoteEditor com a nota */ })
                }
            }
        }
    }
}

// pages/Focus.js
@Composable
fun FocusScreen(navController: NavHostController, modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Focus Screen (Em construção)")
    }
}

// pages/Library.js
@Composable
fun LibraryScreen(navController: NavHostController, modifier: Modifier) {
    val viewModel: LibraryViewModel = viewModel()
    val resources by viewModel.resources.collectAsState()

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Biblioteca de Recursos",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { /* Abrir ResourceUploadDialog */ }) {
            Text("Adicionar Recurso")
        }
        Spacer(modifier = Modifier.height(16.dp))

        if (resources.isEmpty()) {
            EmptyState(message = "Nenhum recurso disponível neste grupo.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(resources) { resource ->
                    ResourceCard(
                        resource = resource,
                        onDownload = viewModel::downloadResource,
                        onClick = { /* Visualizar Recurso */ }
                    )
                }
            }
        }
    }
}
