package com.uniconnect.ui.components.agenda

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.uniconnect.data.model.Task
import java.util.Date
import java.util.UUID

@Composable
fun TaskForm(
    onSave: (Task) -> Unit,
    modifier: Modifier = Modifier
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    // Simplificado para a entrega inicial, a seleção de data e usuário seria mais complexa
    val dueDate = Date(System.currentTimeMillis() + 86400000) // Amanhã
    val assignedTo = "current_user_id"
    val groupId = "default_group_id"

    Column(modifier = modifier.padding(16.dp)) {
        Text("Criar Nova Tarefa")
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Descrição (Opcional)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (title.isNotBlank()) {
                    val newTask = Task(
                        id = UUID.randomUUID().toString(),
                        groupId = groupId,
                        title = title,
                        description = description.takeIf { it.isNotBlank() },
                        dueDate = dueDate,
                        assignedTo = assignedTo
                    )
                    onSave(newTask)
                    title = ""
                    description = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar Tarefa")
        }
    }
}
