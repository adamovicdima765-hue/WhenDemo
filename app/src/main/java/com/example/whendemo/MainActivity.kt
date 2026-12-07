
package com.example.whendemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                DayOfWeekApp()
            }
        }
    }
}

@Composable
fun DayOfWeekApp() {
    var dayNumber by remember { mutableStateOf("") }

    var result by remember {
        mutableStateOf("Здесь появится название дня недели")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Дни недели",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = dayNumber,
            onValueChange = { dayNumber = it },
            label = { Text("Номер дня недели") },
            placeholder = { Text("Введите число от 1 до 7") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val number = dayNumber.trim().toIntOrNull()

                result = when (number) {
                    1 -> "Понедельник"
                    2 -> "Вторник"
                    3 -> "Среда"
                    4 -> "Четверг"
                    5 -> "Пятница"
                    6 -> "Суббота"
                    7 -> "Воскресенье"
                    else -> "Ошибка! Введите число от 1 до 7."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Определить день недели")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = result,
            fontSize = 20.sp
        )
    }
}
