package com.siperju.composecursscurt.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.internal.composableLambda
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.siperju.composecursscurt.ui.screens.FirstScreen
import com.siperju.composecursscurt.ui.screens.SecondScreen


@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screens.FirstScreen.route
    ){
        composable(route = Screens.FirstScreen.route){
            FirstScreen(){
                navController.navigate(Screens.SecondScreen.route)
            }
        }
        composable(route = Screens.SecondScreen.route){
            SecondScreen(){
                navController.popBackStack()
            }
        }
    }
}