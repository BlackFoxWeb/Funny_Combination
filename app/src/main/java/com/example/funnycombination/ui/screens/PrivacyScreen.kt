package com.example.funnycombination.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PrivacyScreen(nav: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "Політика конфіденційності",
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Text(
                text = """
                    Це демо-гра Funny Combination.
                    Ми не збираємо жодних персональних даних.
                    Усі результати зберігаються лише локально на вашому пристрої.
                    Використовуючи цей застосунок, ви погоджуєтесь з цим.
                """.trimIndent()
            )
        }

        Button(
            onClick = { nav.popBackStack() },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Назад")
        }
    }
}
