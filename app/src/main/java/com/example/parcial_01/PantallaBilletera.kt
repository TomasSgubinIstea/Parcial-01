package com.example.parcial_01

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PantallaBilletera(navController: NavController) {
    var saldo by remember { mutableStateOf(10000.0) }
    var retiro by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(24.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Saldo disponible: $${"%.2f".format(saldo)}",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )

        OutlinedTextField(
            value = retiro,
            onValueChange = { retiro = it },
            label = { Text("Monto a retirar") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val monto = retiro.toDoubleOrNull()
                if (monto == null || monto <= 0) {
                    error = "Ingrese un monto válido"
                } else if (monto > saldo) {
                    error = "Saldo insuficiente"
                } else {
                    saldo -= monto
                    error = ""
                    navController.navigate("comprobante/${monto}")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Retirar dinero")
        }

        if (error.isNotEmpty()) {
            Text(text = error, color = Color.Red)
        }
    }
}