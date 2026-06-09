package com.example.prueba_unitaria.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.prueba_unitaria.Calculadora

@Composable
fun PantallaCalculadora(modifier: Modifier = Modifier) {
    val calculadora = Calculadora()
    var numero1 by remember { mutableStateOf("") }
    var numero2 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier.padding(16.dp)
        ) {

            Text(
                text = "Calculadora",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Input para el primer número
            OutlinedTextField(
                value = numero1,
                onValueChange = { numero1 = it },
                label = { Text("Número 1") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp).testTag("input1")
            )

            // Input para el segundo número
            OutlinedTextField(
                value = numero2,
                onValueChange = { numero2 = it },
                label = { Text("Número 2") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).testTag("input2")
            )

            // Botones de operaciones
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = {
                    val n1 = numero1.toIntOrNull() ?: 0
                    val n2 = numero2.toIntOrNull() ?: 0
                    resultado = calculadora.sumar(n1, n2).toString()
                }, modifier = Modifier.testTag("btnSumar")) {
                    Text("+")
                }

                Button(onClick = {
                    val n1 = numero1.toIntOrNull() ?: 0
                    val n2 = numero2.toIntOrNull() ?: 0
                    resultado = calculadora.restar(n1, n2).toString()
                }, modifier = Modifier.testTag("btnRestar")) {
                    Text("-")
                }

                Button(onClick = {
                    val n1 = numero1.toIntOrNull() ?: 0
                    val n2 = numero2.toIntOrNull() ?: 0
                    resultado = calculadora.multiplicar(n1, n2).toString()
                }, modifier = Modifier.testTag("btnMultiplicar")) {
                    Text("*")
                }

                Button(onClick = {
                    val n1 = numero1.toIntOrNull() ?: 0
                    val n2 = numero2.toIntOrNull() ?: 0
                    resultado = try {
                        calculadora.dividir(n1, n2).toString()
                    } catch (e: Exception) {
                        "Error"
                    }
                }, modifier = Modifier.testTag("btnDividir")) {
                    Text("/")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Segundo botón solicitado: Botón para Limpiar
            Button(
                onClick = {
                    numero1 = ""
                    numero2 = ""
                    resultado = ""
                },
                modifier = Modifier.fillMaxWidth().testTag("btnLimpiar")
            ) {
                Text("Limpiar Pantalla")
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Resultado: ",
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = resultado,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.testTag("resultado")
                )
            }
        }
    }
}