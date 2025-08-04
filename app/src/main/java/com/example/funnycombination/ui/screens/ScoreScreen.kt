package com.example.funnycombination.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.funnycombination.data.Score
import com.example.funnycombination.viewmodel.GameViewModel

@Composable
fun ScoreScreen(nav: NavController, vm: GameViewModel) {
    var scores by remember { mutableStateOf<List<Score>>(emptyList()) }

    LaunchedEffect(true) {
        scores = vm.getAll()
    }

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("High Scores", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))

        LazyColumn {
            items(scores) {
                Row(
                    Modifier.fillMaxWidth().padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(it.date)
                    Text("Комбінація: ${it.combo}")
                }
            }
        }

        Spacer(Modifier.height(30.dp))

        Button(onClick = { nav.popBackStack() }) {
            Text("Назад")
        }
    }
}
