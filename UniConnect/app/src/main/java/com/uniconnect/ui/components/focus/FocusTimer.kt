package com.uniconnect.ui.components.focus

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun FocusTimer(modifier: Modifier = Modifier) {
    var isRunning by remember { mutableStateOf(false) }
    var seconds by remember { mutableStateOf(0) }
    val focusDuration = 25 * 60 // 25 minutos em segundos

    LaunchedEffect(isRunning) {
        while (isRunning && seconds < focusDuration) {
            delay(1000)
            seconds++
        }
        if (seconds >= focusDuration) {
            isRunning = false
            // Lógica para notificar o fim da sessão de foco
        }
    }

    val minutes = seconds / 60
    val remainingSeconds = seconds % 60
    val timeDisplay = String.format("%02d:%02d", minutes, remainingSeconds)

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Sessão de Foco",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = timeDisplay,
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { isRunning = !isRunning }) {
                Icon(
                    imageVector = if (isRunning) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                    contentDescription = if (isRunning) "Parar" else "Iniciar",
                    modifier = Modifier.size(24.dp)
                )
                Text(text = if (isRunning) " Parar" else " Iniciar")
            }
            Button(onClick = {
                isRunning = false
                seconds = 0
            }) {
                Text("Resetar")
            }
        }
    }
}
