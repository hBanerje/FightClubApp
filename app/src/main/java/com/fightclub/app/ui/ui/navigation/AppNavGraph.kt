package com.fightclub.app.ui.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.fightclub.app.ui.ui.screens.fight.FightResultScreen
import com.fightclub.app.ui.ui.screens.onboarding.CreateFighterScreen
import com.fightclub.app.ui.ui.screens.swipe.SwipeScreen

@Composable
fun AppNavGraph(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.CREATE_FIGHTER
    ) {
        composable(Routes.CREATE_FIGHTER) {
            CreateFighterScreen(navController)
        }

        composable(Routes.SWIPE) {
            SwipeScreen(navController)
        }

//        composable(Routes.TRAINING) {
//            TrainingScreen(navController)
//        }

//        composable(Routes.PROFILE) {
//            ProfileScreen(navController)
//        }

        composable(Routes.FIGHT_RESULT) {
            FightResultScreen(navController)
        }

//        composable(Routes.LEADERBOARD) {
//            LeaderboardScreen(navController)
//        }

    }
}