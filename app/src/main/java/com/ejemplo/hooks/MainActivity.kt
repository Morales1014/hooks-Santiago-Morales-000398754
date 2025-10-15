package com.ejemplo.hooks // Paquete Confirmado

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity // Solo para 2.02

// Si estás en la rama 2.01 o 2.03, usa ComponentActivity:
// class MainActivity : ComponentActivity() { ... }

// Si estás en la rama 2.02, usa AppCompatActivity (ver código separado abajo):
// class MainActivity : AppCompatActivity() { ... }


class MainActivity : ComponentActivity() { // Usamos ComponentActivity para las ramas Compose (2.01, 2.03, 2.04-2.06)

    // Código para 2.01: Ciclo de Vida
    private val TAG = "LifeCycleActivity"

    // Código para 2.06: Intent
    private val USER_NAME_KEY = "USER_NAME"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Registro de Callbacks (Actividad 2.01)
        Log.d(TAG, "onCreate")

        setContent {
            MaterialTheme { // NECESARIO para que Compose funcione
                // Cambia el Composable según la rama activa:
                // 1. Para 2.01:
                // Greeting("Revisa Logcat filtrando por: $TAG")

                // 2. Para 2.03:
                // NameFormScreen()

                // 3. Para 2.04 a 2.06:
                LaunchScreen()
            }
        }
    }

    // Métodos del Ciclo de Vida (Actividad 2.01)
    override fun onRestart() { super.onRestart(); Log.d(TAG, "onRestart") }
    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy") }

    // Guardar/Restaurar Estado (Actividad 2.01)
    override fun onSaveInstanceState(outState: Bundle) { super.onSaveInstanceState(outState); Log.d(TAG, "onSaveInstanceState") }
    override fun onRestoreInstanceState(savedInstanceState: Bundle) { super.onRestoreInstanceState(savedInstanceState); Log.d(TAG, "onRestoreInstanceState") }
}

@Composable
fun Greeting(message: String) {
    // UI simple para 2.01
    Text(text = message, modifier = Modifier.fillMaxSize())
}

@Composable
fun NameFormScreen() {
    // UI con rememberSaveable para 2.03
    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var fullName by rememberSaveable { mutableStateOf("") }

    Column(Modifier.padding(24.dp).fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Top) {
        Text("Formulario de Saludo", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(value = firstName, onValueChange = { firstName = it }, label = { Text("Primer Nombre") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = lastName, onValueChange = { lastName = it }, label = { Text("Apellido") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        Button(onClick = { fullName = "Hola, $firstName $lastName! (Estado persistente)" }) {
            Text("Saludar")
        }
        if (fullName.isNotEmpty()) {
            Spacer(Modifier.height(24.dp))
            Text(fullName, style = MaterialTheme.typography.headlineSmall)
        }
    }
}

@Composable
fun LaunchScreen() {
    // UI con Intent para 2.04 - 2.06
    val context = LocalContext.current
    var name by remember { mutableStateOf("Nombre Prueba") }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Actividad 1: Introduce tu nombre")
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(24.dp))

        Button(onClick = {
            // Lanza la SecondActivity y pasa el dato
            val intent = Intent(context, SecondActivity::class.java).apply {
                putExtra("USER_NAME", name)
            }
            context.startActivity(intent)
        }) {
            Text("Ir a la Segunda Actividad")
        }
    }
}