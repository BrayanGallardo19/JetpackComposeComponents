package com.example.componentsjetpackcompose

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.componentsjetpackcompose.components.ButtonsScreen
import com.example.componentsjetpackcompose.components.CheckBoxScreen
import com.example.componentsjetpackcompose.components.IconsScreen
import com.example.componentsjetpackcompose.components.ImageScreen
import com.example.componentsjetpackcompose.components.RadioButtonScreen
import com.example.componentsjetpackcompose.components.ScrollScreen
import com.example.componentsjetpackcompose.components.SwitchScreen
import com.example.componentsjetpackcompose.components.TextFieldScreen
import com.example.componentsjetpackcompose.components.TextScreen

@Composable
fun NavHostController() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController)
        }
        composable("text") {
            TextScreen(navController)
        }
        composable("icon") {
            IconsScreen(navController)
        }
        composable("scroll") {
            ScrollScreen(navController)
        }
        composable("button") {
            ButtonsScreen(navController)
        }
        composable("textfield") {
            TextFieldScreen(navController)
        }
        composable("checkbox") {
            CheckBoxScreen(navController)
        }
        composable("switch") {
            SwitchScreen(navController)
        }
        composable("radiobutton") {
            RadioButtonScreen(navController)
        }
        composable("image") {
            ImageScreen(navController)
        }
    }
}

