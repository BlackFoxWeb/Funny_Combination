package com.example.funnycombination

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.funnycombination.navigation.NavGraph
import com.example.funnycombination.ui.theme.FunnyCombinationTheme
import com.example.funnycombination.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            FunnyCombinationTheme {
                val vm: GameViewModel = viewModel()
                NavGraph(vm)
            }
        }
    }
}
