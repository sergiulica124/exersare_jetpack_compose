package com.siperju.composecursscurt.ui.navigation

sealed class Screens(val route: String) {

    data object FirstScreen: Screens("firstScreen")

    data object SecondScreen: Screens("secondScreen")

}