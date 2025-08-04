package com.example.funnycombination.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.funnycombination.viewmodel.GameViewModel

@Composable
fun ResultScreen(nav: NavController, vm: GameViewModel) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(30.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Гру завершено!", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))
        Text("Результат: ${vm.lvl - 1}")
        Spacer(Modifier.height(10.dp))
        Text("Результат збережено у High Score!")

        Spacer(Modifier.height(30.dp))
        Button(onClick = {
            vm.start()
            nav.navigate("game") {
                popUpTo("result") { inclusive = true }
            }
        }) {
            Text("Грати знову")
        }

        Spacer(Modifier.height(10.dp))

        Button(onClick = {
            nav.navigate("menu") {
                popUpTo("result") { inclusive = true }
            }
        }) {
            Text("Головне меню")
        }
    }
}
