package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlin.math.floor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                CalculatorScreen()
            }
        }
    }
}

@Composable
fun CalculatorScreen() {
    // Состояние калькулятора
    var currentInput by remember { mutableStateOf("0") }
    var firstOperand by remember { mutableStateOf(0.0) }
    var operator by remember { mutableStateOf("") }
    var waitingForSecond by remember { mutableStateOf(false) }
    var expression by remember { mutableStateOf("") }

    fun formatNumber(value: Double): String {
        return if (value == floor(value) && !value.isNaN()) {
            value.toLong().toString()
        } else {
            value.toString()
        }
    }

    fun onDigit(digit: String) {
        currentInput = if (waitingForSecond) {
            waitingForSecond = false
            digit
        } else {
            if (currentInput == "0") digit else currentInput + digit
        }
    }

    fun onDot() {
        if (waitingForSecond) {
            currentInput = "0."
            waitingForSecond = false
        } else if (!currentInput.contains(".")) {
            currentInput += "."
        }
    }

    fun onOperator(op: String) {
        firstOperand = currentInput.toDouble()
        operator = op
        waitingForSecond = true
        expression = "$currentInput $op"
    }

    fun onEquals() {
        if (operator.isEmpty()) return
        val second = currentInput.toDouble()
        expression = "$firstOperand $operator $second ="
        val result = when (operator) {
            "+" -> firstOperand + second
            "−" -> firstOperand - second
            "×" -> firstOperand * second
            "÷" -> if (second != 0.0) firstOperand / second else Double.NaN
            else -> second
        }
        currentInput = formatNumber(result)
        operator = ""
        waitingForSecond = false
    }

    fun onClear() {
        currentInput = "0"
        firstOperand = 0.0
        operator = ""
        waitingForSecond = false
        expression = ""
    }

    fun onNegate() {
        val v = currentInput.toDoubleOrNull() ?: return
        currentInput = formatNumber(-v)
    }

    fun onPercent() {
        val v = currentInput.toDoubleOrNull() ?: return
        currentInput = formatNumber(v / 100)
    }

    // Цвета кнопок
    val colorFunc = Color(0xFF505050)
    val colorNum  = Color(0xFF333333)
    val colorOp   = Color(0xFFFF9500)
    val colorBg   = Color(0xFF1A1A1A)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorBg)
            .padding(12.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        // Экран
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = expression,
                color = Color(0xFF888888),
                fontSize = 20.sp
            )
            Text(
                text = currentInput,
                color = Color.White,
                fontSize = 56.sp,
                fontWeight = FontWeight.Light,
                textAlign = TextAlign.End,
                maxLines = 1
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Ряд 1
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("AC",  colorFunc, Modifier.weight(1f)) { onClear() }
            CalcButton("+/-", colorFunc, Modifier.weight(1f)) { onNegate() }
            CalcButton("%",   colorFunc, Modifier.weight(1f)) { onPercent() }
            CalcButton("÷",   colorOp,   Modifier.weight(1f)) { onOperator("÷") }
        }
        Spacer(modifier = Modifier.height(8.dp))

        // Ряд 2
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("7", colorNum, Modifier.weight(1f)) { onDigit("7") }
            CalcButton("8", colorNum, Modifier.weight(1f)) { onDigit("8") }
            CalcButton("9", colorNum, Modifier.weight(1f)) { onDigit("9") }
            CalcButton("×", colorOp,  Modifier.weight(1f)) { onOperator("×") }
        }
        Spacer(modifier = Modifier.height(8.dp))

        // Ряд 3
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("4", colorNum, Modifier.weight(1f)) { onDigit("4") }
            CalcButton("5", colorNum, Modifier.weight(1f)) { onDigit("5") }
            CalcButton("6", colorNum, Modifier.weight(1f)) { onDigit("6") }
            CalcButton("−", colorOp,  Modifier.weight(1f)) { onOperator("−") }
        }
        Spacer(modifier = Modifier.height(8.dp))

        // Ряд 4
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("1", colorNum, Modifier.weight(1f)) { onDigit("1") }
            CalcButton("2", colorNum, Modifier.weight(1f)) { onDigit("2") }
            CalcButton("3", colorNum, Modifier.weight(1f)) { onDigit("3") }
            CalcButton("+", colorOp,  Modifier.weight(1f)) { onOperator("+") }
        }
        Spacer(modifier = Modifier.height(8.dp))

        // Ряд 5
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("0", colorNum, Modifier.weight(2f)) { onDigit("0") }
            CalcButton(".", colorNum, Modifier.weight(1f)) { onDot() }
            CalcButton("=", colorOp,  Modifier.weight(1f)) { onEquals() }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun CalcButton(
    text: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(72.dp),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor)
    ) {
        Text(
            text = text,
            fontSize = 24.sp,
            fontWeight = FontWeight.Normal,
            color = Color.White
        )
    }
}