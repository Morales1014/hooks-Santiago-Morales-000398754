package com.ejemplo.hooks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val receivedName = intent.getStringExtra("USER_NAME") ?: "Invitado"

        setContent {
            MaterialTheme {
                SecondScreen(receivedName)
            }
        }
    }
}

@Composable
fun SecondScreen(name: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Actividad 2: Datos Recibidos", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Text("Hola, $name! Has llegado a la segunda pantalla.", style = MaterialTheme.typography.bodyLarge)
    }
}