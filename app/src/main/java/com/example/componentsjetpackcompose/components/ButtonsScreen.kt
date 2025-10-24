package com.example.componentsjetpackcompose.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ButtonsScreen(navController: NavHostController) {
    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            navigationIcon = {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back Icon")
                }
            },
            title = { Text("Buttons Screen") }
        )
    }) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            Box(
                modifier = Modifier.background(Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text("IconButton")

            }
            Row {
                IconButton(
                    onClick = { println("Icon Button") }, modifier = Modifier.size(90.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "probar Icon Button",
                        modifier = Modifier.size(90.dp)
                    )
                }
                IconButton(
                    onClick = { println("Icon Button") }, modifier = Modifier.size(90.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "probar Icon Button",
                        tint = Color.Red,
                        modifier = Modifier.size(90.dp)
                    )
                }
                IconButton(
                    onClick = { println("Icon Button") }, modifier = Modifier.size(90.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Face,
                        contentDescription = "probar Icon Button",
                        tint = Color.Cyan,
                        modifier = Modifier.size(90.dp)
                    )
                }

            }

            Box(
                modifier = Modifier.background(Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text("Elevated Button")

            }

            ElevatedButton(
                onClick = { println("Probando Elevated Button") },
                elevation = ButtonDefaults.elevatedButtonElevation(
                    defaultElevation = 5.dp
                ),
                modifier = Modifier.padding(horizontal = 50.dp, vertical = 10.dp)
                    .width(300.dp)
            ) {
                Text("Elevated Button", fontSize = 18.sp)
            }

            Box(
                modifier = Modifier.background(Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text("Outlined Button")

            }
            OutlinedButton(
                modifier = Modifier.padding(horizontal = 50.dp, vertical = 10.dp)
                    .width(300.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White,

                    ),
                border = BorderStroke(width = 2.dp, color = Color.Black),
                onClick = { println("Probando Outlined Button") })

            {
                Text("Outlined Button", fontSize = 18.sp)
            }
            Box(
                modifier = Modifier.background(Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text("FilledTonalButton")

            }

            FilledTonalButton(
                modifier = Modifier.padding(horizontal = 50.dp, vertical = 10.dp)
                    .width(300.dp), onClick = { println("Probando FilledTonalButton") }) {
                Text("FilledTonalButton", fontSize = 18.sp)
            }

            Box(
                modifier = Modifier.background(Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text("FilledIconButton")

            }

            FilledTonalButton(
                modifier = Modifier.padding(horizontal = 50.dp, vertical = 10.dp)
                    , onClick = { println("Probando FilledIconButton") }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Icono de agregar",
                    modifier = Modifier.size(24.dp)
                )
            }

            Box(
                modifier = Modifier.background(Color.Cyan)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text("FilledIconButton")

            }

        }
    }
}
