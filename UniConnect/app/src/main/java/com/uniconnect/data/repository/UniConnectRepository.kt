package com.uniconnect.data.repository

import com.uniconnect.data.model.FocusSession
import com.uniconnect.data.model.Group
import com.uniconnect.data.model.Note
import com.uniconnect.data.model.Resource
import com.uniconnect.data.model.Task
import com.uniconnect.data.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Date
import java.util.UUID

class UniConnectRepository {

    // --- Dados Simulados ---
    private val currentUser = User(
        id = "user1",
        name = "João da Silva",
        email = "joao@uniconnect.com",
        profileImageUrl = null
    )

    private val _groups = MutableStateFlow(
        listOf(
            Group(
                id = "group1",
                name = "Projeto Final - Mobile",
                description = "Grupo para desenvolvimento do app UniConnect.",
                members = listOf("user1", "user2", "user3"),
                adminId = "user1",
                createdAt = Date()
            ),
            Group(
                id = "group2",
                name = "Cálculo I - Turma A",
                description = "Grupo de estudos para as provas de Cálculo I.",
                members = listOf("user1", "user4"),
                adminId = "user4",
                createdAt = Date()
            )
        )
    )
    val groups: StateFlow<List<Group>> = _groups.asStateFlow()

    private val _tasks = MutableStateFlow(
        listOf(
            Task(
                id = "task1",
                groupId = "group1",
                title = "Definir Arquitetura MVVM",
                description = "Escolher entre Compose e Views.",
                dueDate = Date(System.currentTimeMillis() + 86400000), // Amanhã
                assignedTo = "user1",
                isCompleted = true
            ),
            Task(
                id = "task2",
                groupId = "group1",
                title = "Implementar Modelos de Dados",
                description = "Criar todas as data classes.",
                dueDate = Date(System.currentTimeMillis() + 2 * 86400000), // Depois de amanhã
                assignedTo = "user1",
                isCompleted = false
            ),
            Task(
                id = "task3",
                groupId = "group2",
                title = "Revisar Integrais",
                description = "Capítulo 3 do livro.",
                dueDate = Date(System.currentTimeMillis() + 3 * 86400000),
                assignedTo = "user4",
                isCompleted = false
            )
        )
    )
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    private val _notes = MutableStateFlow(
        listOf(
            Note(
                id = "note1",
                userId = "user1",
                title = "Ideias para o Dashboard",
                content = "Adicionar gráfico de progresso e atalhos rápidos.",
                createdAt = Date(),
                updatedAt = Date()
            ),
            Note(
                id = "note2",
                userId = "user1",
                title = "Anotações de POO",
                content = "Conceitos de Herança e Polimorfismo em Kotlin.",
                createdAt = Date(),
                updatedAt = Date()
            )
        )
    )
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    private val _resources = MutableStateFlow(
        listOf(
            Resource(
                id = "res1",
                groupId = "group1",
                title = "Guia de Estilos Kotlin",
                description = "Padrões de código para o projeto.",
                fileUrl = "http://example.com/kotlin-style.pdf",
                uploadedBy = "user2",
                uploadedAt = Date()
            ),
            Resource(
                id = "res2",
                groupId = "group2",
                title = "Lista de Exercícios 1",
                description = "Exercícios de fixação sobre derivadas.",
                fileUrl = "http://example.com/lista1.doc",
                uploadedBy = "user4",
                uploadedAt = Date()
            )
        )
    )
    val resources: StateFlow<List<Resource>> = _resources.asStateFlow()

    private val _focusSessions = MutableStateFlow(
        listOf(
            FocusSession("foc1", "user1", 25, Date(), Date(), true),
            FocusSession("foc2", "user1", 50, Date(), Date(), true)
        )
    )
    val focusSessions: StateFlow<List<FocusSession>> = _focusSessions.asStateFlow()

    // --- Funções de Acesso ---
    fun getCurrentUser(): User = currentUser

    fun getUpcomingTasks(): List<Task> {
        return _tasks.value.filter { !it.isCompleted }.sortedBy { it.dueDate }
    }

    fun toggleTaskCompletion(taskId: String, isCompleted: Boolean) {
        _tasks.value = _tasks.value.map {
            if (it.id == taskId) it.copy(isCompleted = isCompleted) else it
        }
    }

    fun getNotesByUserId(userId: String): List<Note> {
        return _notes.value.filter { it.userId == userId }.sortedByDescending { it.updatedAt }
    }

    fun addNote(note: Note) {
        _notes.value = _notes.value + note
    }

    fun getResourcesByGroupId(groupId: String): List<Resource> {
        return _resources.value.filter { it.groupId == groupId }.sortedByDescending { it.uploadedAt }
    }

    // Funções de CRUD simplificadas para demonstração
    fun getGroupById(groupId: String): Group? = _groups.value.find { it.id == groupId }
}
