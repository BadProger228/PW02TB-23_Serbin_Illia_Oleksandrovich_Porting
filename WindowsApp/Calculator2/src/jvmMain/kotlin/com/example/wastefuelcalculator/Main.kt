package com.example.wastefuelcalculator

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {

    Window(
        onCloseRequest = ::exitApplication,
        title = "Waste Fuel Emission Calculator"
    ) {

        MaterialTheme {
            App()
        }
    }
}

@Composable
fun App() {

    var coal by remember { mutableStateOf("") }
    var oil by remember { mutableStateOf("") }
    var gas by remember { mutableStateOf("") }

    var result by remember { mutableStateOf("") }

    val calculator = EmissionCalculator()

    Column(
        modifier = Modifier.fillMaxSize().padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Waste Fuel Emission Calculator",
            style = MaterialTheme.typography.h5
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = coal,
            onValueChange = { coal = it },
            label = { Text("Coal amount") }
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = oil,
            onValueChange = { oil = it },
            label = { Text("Oil fuel amount") }
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = gas,
            onValueChange = { gas = it },
            label = { Text("Natural gas amount") }
        )

        Spacer(Modifier.height(20.dp))

        Button(onClick = {

            try {

                val coalValue = coal.toDoubleOrNull() ?: 0.0
                val oilValue = oil.toDoubleOrNull() ?: 0.0
                val gasValue = gas.toDoubleOrNull() ?: 0.0

                val coalProps = FuelProperties(20.47, 25.20, 0.8, 1.5)
                val oilProps = FuelProperties(40.40, 0.15, 1.0, 0.0)
                val gasProps = FuelProperties(0.0, 0.0, 0.0, 0.0)

                val efficiency = 0.985

                val emissionCoal = calculator.emissionRate(coalProps, efficiency)
                val emissionOil = calculator.emissionRate(oilProps, efficiency)
                val emissionGas = 0.0

                val grossCoal =
                    calculator.totalEmission(emissionCoal, coalProps.qValue, coalValue)

                val grossOil =
                    calculator.totalEmission(emissionOil, oilProps.qValue, oilValue)

                val grossGas =
                    calculator.totalEmission(emissionGas, gasProps.qValue, gasValue)

                result = buildString {

                    appendLine("Coal emission rate: ${"%.2f".format(emissionCoal)} g/GJ")
                    appendLine("Coal total emission: ${"%.2f".format(grossCoal)} t\n")

                    appendLine("Oil emission rate: ${"%.2f".format(emissionOil)} g/GJ")
                    appendLine("Oil total emission: ${"%.2f".format(grossOil)} t\n")

                    appendLine("Gas emission rate: ${"%.2f".format(emissionGas)} g/GJ")
                    appendLine("Gas total emission: ${"%.2f".format(grossGas)} t")
                }

            } catch (e: Exception) {

                result = "Input error"
            }

        }) {

            Text("Calculate")

        }

        Spacer(Modifier.height(20.dp))

        Text(result)
    }
}