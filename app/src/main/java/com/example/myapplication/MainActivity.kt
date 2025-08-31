package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Teclado()
        }
    }
}

@Composable
fun Teclado() {
    var display by remember { mutableStateOf("") }
    var operador by remember { mutableStateOf("") }
    var primeiroNumero by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = display,
            fontSize = 32.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )


        Row { MyButton("1") { display += "1" } ; MyButton("2") { display += "2" } ; MyButton("3") { display += "3" } ; MyButton("+") {
            if(display.isNotEmpty()) {
                operador = "+"
                primeiroNumero = display
                display = ""
            }
        } }
        Row { MyButton("4") { display += "4" } ; MyButton("5") { display += "5" } ; MyButton("6") { display += "6" } ; MyButton("-") {
            if(display.isNotEmpty()) {
                operador = "-"
                primeiroNumero = display
                display = ""
            }
        } }
        Row { MyButton("7") { display += "7" } ; MyButton("8") { display += "8" } ; MyButton("9") { display += "9" } ; MyButton("x") {
            if(display.isNotEmpty()) {
                operador = "*"
                primeiroNumero = display
                display = ""
            }
        } }
        Row {
            MyButton("C") {
                display = ""
                primeiroNumero = ""
                operador = ""
            }
            MyButton("0") { display += "0" }
            MyButton("=") {
                if(primeiroNumero.isNotEmpty() && display.isNotEmpty()) {
                    val resultado = calcular(primeiroNumero.toDouble(), operador, display.toDouble())
                    display = if(resultado % 1.0 == 0.0) resultado.toInt().toString() else resultado.toString()
                    primeiroNumero = ""
                    operador = ""
                }
            }
            MyButton("/") {
                if(display.isNotEmpty()) {
                    operador = "/"
                    primeiroNumero = display
                    display = ""
                }
            }
        }
    }
}

@Composable
fun MyButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .width(80.dp)
            .height(80.dp)
            .padding(4.dp)
    ) {
        Text(text, fontSize = 24.sp)
    }
}


fun calcular(num1: Double, operador: String, num2: Double): Double {
    return when (operador) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> num1 / num2
        else -> 0.0
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTeclado() {
    Teclado()
}
