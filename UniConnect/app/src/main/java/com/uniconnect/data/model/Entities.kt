package com.uniconnect.data.model

import java.util.Date

// entities/User.json
data class User(
    val id: String,
    val name: String,
    val email: String,
    val profileImageUrl: String? = null,
    val groups: List<String> = emptyList() // IDs dos grupos
)

// entities/Group.json
data class Group(
    val id: String,
    val name: String,
    val description: String,
    val members: List<String>, // IDs dos usuários
    val adminId: String,
    val createdAt: Date
)

// entities/Message.json
data class Message(
    val id: String,
    val groupId: String,
    val senderId: String,
    val content: String,
    val timestamp: Date,
    val isFile: Boolean = false,
    val fileUrl: String? = null
)

// entities/Task.json
data class Task(
    val id: String,
    val groupId: String,
    val title: String,
    val description: String? = null,
    val dueDate: Date,
    val assignedTo: String, // User ID
    val isCompleted: Boolean = false
)

// entities/Note.json
data class Note(
    val id: String,
    val userId: String,
    val title: String,
    val content: String,
    val createdAt: Date,
    val updatedAt: Date
)

// entities/Resource.json
data class Resource(
    val id: String,
    val groupId: String,
    val title: String,
    val description: String? = null,
    val fileUrl: String,
    val uploadedBy: String, // User ID
    val uploadedAt: Date
)

// entities/FocusSession.json
data class FocusSession(
    val id: String,
    val userId: String,
    val durationMinutes: Int,
    val startTime: Date,
    val endTime: Date,
    val completed: Boolean
)
