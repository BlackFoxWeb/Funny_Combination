package com.example.funnycombination.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.example.funnycombination.ui.screens.*
import com.example.funnycombination.viewmodel.GameViewModel

@Composable
fun NavGraph(vm: GameViewModel) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "splash") {
        composable("splash") { SplashScreen(nav) }
        composable("menu") { MenuScreen(nav) }
        composable("game") { GameScreen(nav, vm) }
        composable("result") { ResultScreen(nav, vm) }
        composable("score") { ScoreScreen(nav, vm) }
        composable("privacy") { PrivacyScreen(nav) }
    }
}
