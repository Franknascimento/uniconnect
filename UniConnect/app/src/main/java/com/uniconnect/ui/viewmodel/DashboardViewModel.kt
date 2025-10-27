package com.uniconnect.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uniconnect.data.model.Group
import com.uniconnect.data.model.Task
import com.uniconnect.data.repository.UniConnectRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

data class DashboardUiState(
    val stats: List<Pair<String, String>> = emptyList(),
    val upcomingTasks: List<Task> = emptyList(),
    val recentGroups: List<Group> = emptyList(),
    val isLoading: Boolean = true
)

class DashboardViewModel(private val repository: UniConnectRepository = UniConnectRepository()) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            combine(repository.tasks, repository.groups, repository.focusSessions) { tasks, groups, sessions ->
                val upcomingTasks = tasks.filter { !it.isCompleted }.sortedBy { it.dueDate }
                val recentGroups = groups.take(3) // Exemplo: 3 grupos mais recentes

                val completedTasks = tasks.count { it.isCompleted }
                val totalTasks = tasks.size
                val totalFocusMinutes = sessions.sumOf { it.durationMinutes }

                val stats = listOf(
                    "Tarefas Concluídas" to "$completedTasks/$totalTasks",
                    "Grupos Ativos" to groups.size.toString(),
                    "Minutos de Foco" to totalFocusMinutes.toString()
                )

                DashboardUiState(
                    stats = stats,
                    upcomingTasks = upcomingTasks,
                    recentGroups = recentGroups,
                    isLoading = false
                )
            }.collect { _uiState.value = it }
        }
    }

    fun toggleTaskCompletion(task: Task, isCompleted: Boolean) {
        viewModelScope.launch {
            repository.toggleTaskCompletion(task.id, isCompleted)
        }
    }
}
