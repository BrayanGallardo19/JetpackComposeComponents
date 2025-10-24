package com.example.componentsjetpackcompose.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextScreen(navController: NavHostController) {
    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            navigationIcon = {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(imageVector = Icons.Default.ArrowBack,contentDescription = "Back Icon")
                }
            },
            title = { Text("Text Screen") }
        )
    }) {
        innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            Text(text = "Esto es un texto", fontSize = 30.sp)
            HorizontalDivider()
            Text(text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et " +
                    "dolore magna aliqua. Ut enim ad minim" +
                    " veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in " +
                    "reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatu" +
                    "r. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.")
            HorizontalDivider()
            Text(modifier = Modifier.padding(16.dp)
                , text = buildAnnotatedString {
                    append("Hola mi nombre es " )

                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = Color.Red)){
                        append("Brayan Gallardo")
                    }
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = Color.Green)){
                        append(" y soy estudiante de Programación")
                    }              }
                , fontSize = 18.sp)
        }
    }
}
