package com.example.componentsjetpackcompose.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import com.example.componentsjetpackcompose.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImageScreen(navController: NavHostController) {
    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            navigationIcon = {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back Icon")
                }
            },
            title = { Text("Image Screen") }
        )
    }) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            Image(
                painter = painterResource(R.drawable.ic_launcher_background),
                contentDescription = "Sample Image"
            )

            Image(painter = painterResource(R.drawable.ic_launcher_foreground)
                , contentDescription = "Sample Image")

            Box(){
                Image(
                    modifier = Modifier.background(Color.Green),
                    painter = painterResource(R.drawable.ic_launcher_foreground)
                    , contentDescription = "Sample Image")
            }

        }
    }
}
