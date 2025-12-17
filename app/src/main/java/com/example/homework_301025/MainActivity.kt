package com.example.homework_301025

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorApp()
        }
    }
}

@Composable
fun CalculatorApp() {
    var display by remember { mutableStateOf("0") }
    var firstOperand by remember { mutableStateOf<Double?>(null) }
    var currentOperator by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Дисплей
        Text(
            text = display,
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )

        // Цифровые кнопки
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("7", "8", "9", "/").forEach { value ->
                CalculatorButton(value) {
                    when {
                        value in listOf("+", "-", "*", "/") -> {
                            if (display != "0") {
                                firstOperand = display.toDouble()
                                currentOperator = value
                                display = "0"
                            }
                        }
                        else -> {
                            if (display == "0") display = value
                            else display += value
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("4", "5", "6", "*").forEach { value ->
                CalculatorButton(value) {
                    when {
                        value in listOf("+", "-", "*", "/") -> {
                            if (display != "0") {
                                firstOperand = display.toDouble()
                                currentOperator = value
                                display = "0"
                            }
                        }
                        else -> {
                            if (display == "0") display = value
                            else display += value
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("1", "2", "3", "-").forEach { value ->
                CalculatorButton(value) {
                    when {
                        value in listOf("+", "-", "*", "/") -> {
                            if (display != "0") {
                                firstOperand = display.toDouble()
                                currentOperator = value
                                display = "0"
                            }
                        }
                        else -> {
                            if (display == "0") display = value
                            else display += value
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("0", "C", "=", "+").forEach { value ->
                CalculatorButton(value) {
                    when (value) {
                        "C" -> {
                            display = "0"
                            firstOperand = null
                            currentOperator = null
                        }
                        "=" -> {
                            if (firstOperand != null && currentOperator != null && display != "0") {
                                val secondOperand = display.toDouble()
                                val result = when (currentOperator) {
                                    "+" -> firstOperand!! + secondOperand
                                    "-" -> firstOperand!! - secondOperand
                                    "*" -> firstOperand!! * secondOperand
                                    "/" -> if (secondOperand != 0.0) firstOperand!! / secondOperand else Double.NaN
                                    else -> 0.0
                                }
                                display = if (result.isNaN()) "Error" else result.toString()
                                firstOperand = null
                                currentOperator = null
                            }
                        }
                        in listOf("+", "-", "*", "/") -> {
                            if (display != "0") {
                                firstOperand = display.toDouble()
                                currentOperator = value
                                display = "0"
                            }
                        }
                        else -> {
                            if (display == "0") display = value
                            else display += value
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(70.dp)
    ) {
        Text(text = text, fontSize = 20.sp)
    }
}