package com.example.funnycombination.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.funnycombination.viewmodel.GameViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun GameScreen(nav: NavController, vm: GameViewModel) {
    val shownEmoji = remember { mutableStateOf("") }
    val listka = listOf("\uD83D\uDE0E", "\uD83D\uDE05", "\uD83D\uDE01", "\uD83E\uDD7A", "\uD83E\uDD2F")

    //первый старт
    LaunchedEffect(Unit) {
        vm.start()
    }

    LaunchedEffect(vm.showSequence.value) {
        if (vm.showSequence.value) {
            for (i in vm.gameSeq.indices) {
                shownEmoji.value = vm.gameSeq[i]
                delay(1000)
            }
            shownEmoji.value = ""
            vm.showSequence.value = false
        }
    }

    Column(
        Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Рівень: ${vm.lvl}", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(30.dp))

        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            Text(shownEmoji.value, fontSize = 48.sp)
        }

        Spacer(Modifier.height(40.dp))

        if (!vm.showSequence.value) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listka.forEach {
                    Text(
                        text = it,
                        fontSize = 40.sp,
                        modifier = Modifier
                            .clickable {
                                val ok = vm.click(it)
                                if (!ok) {
                                    vm.saveScore()
                                    nav.navigate("result")
                                }
                            }
                    )
                }
            }
        } else {
            Text("Дивись уважно...", color = Color.Gray)
        }
    }
}



