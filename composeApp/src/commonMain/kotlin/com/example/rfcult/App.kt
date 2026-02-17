package com.example.rfcult

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource

import rfcult.composeapp.generated.resources.Res
import rfcult.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    MaterialTheme {
        var nombre by remember { mutableStateOf("") }
        var paterno by remember { mutableStateOf("") }
        var materno by remember { mutableStateOf("") }
        // Para la fecha pedimos formato YYMMDD para hacerlo dinámico fácilmente
        var fecha by remember { mutableStateOf("") }

        // Cálculo reactivo: se actualiza cada que cambia un estado
        val rfcCalculado = remember(nombre, paterno, materno, fecha) {
            RfcCalculator.calcular(nombre, paterno, materno, fecha)
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Visualización dinámica en tiempo real
            Text(
                text = "RFC Calculado:",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = rfcCalculado.ifEmpty { "Esperando datos..." },
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Formularios
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre(s)") },
                modifier = Modifier.fillMaxWidth(0.6f).padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = paterno,
                onValueChange = { paterno = it },
                label = { Text("Apellido Paterno") },
                modifier = Modifier.fillMaxWidth(0.6f).padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = materno,
                onValueChange = { materno = it },
                label = { Text("Apellido Materno") },
                modifier = Modifier.fillMaxWidth(0.6f).padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = fecha,
                onValueChange = { if (it.length <= 6) fecha = it },
                label = { Text("Fecha Nacimiento (YYMMDD)") },
                modifier = Modifier.fillMaxWidth(0.6f)
            )
        }
    }
}