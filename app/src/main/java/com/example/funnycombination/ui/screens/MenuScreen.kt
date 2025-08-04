package com.example.funnycombination.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun MenuScreen(nav: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = { nav.navigate("game") }, modifier = Modifier.fillMaxWidth()) {
            Text("Грати")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = { nav.navigate("score") }, modifier = Modifier.fillMaxWidth()) {
            Text("High Score")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = { nav.navigate("privacy") }, modifier = Modifier.fillMaxWidth()) {
            Text("Privacy Policy")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = { System.exit(0) }, modifier = Modifier.fillMaxWidth()) {
            Text("Вихід")
        }
    }
}
