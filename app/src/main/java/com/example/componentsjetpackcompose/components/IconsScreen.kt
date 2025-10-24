package com.example.componentsjetpackcompose.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bathtub
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.sharp.Edit
import androidx.compose.material.icons.twotone.Stars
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IconsScreen(navController: NavHostController) {
    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            navigationIcon = {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(imageVector = Icons.Default.ArrowBack,contentDescription = "Back Icon")
                }
            },
            title = { Text("Icons Screen") }
        )
    }) {
            innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Row {  Icon(imageVector = Icons.Default.Edit,
                contentDescription = "Edit Icon",
                tint = Color.Blue,
                modifier = Modifier.padding(16.dp)
                    .size(100.dp))
                HorizontalDivider()
                Icon(imageVector = Icons.Filled.Edit,
                    contentDescription = "Edit Icon",
                    tint = Color.Blue,
                    modifier = Modifier.padding(16.dp)
                        .size(100.dp))
                HorizontalDivider()
                Icon(imageVector = Icons.Outlined.Edit,
                    contentDescription = "Edit Icon",
                    tint = Color.Blue,
                    modifier = Modifier.padding(16.dp)
                        .size(100.dp)) }
           Row { Icon(imageVector = Icons.Sharp.Edit,
               contentDescription = "Edit Icon",
               tint = Color.Blue,
               modifier = Modifier.padding(16.dp)
                   .size(100.dp))
               Icon(imageVector = Icons.AutoMirrored.Default.ArrowBack,
                   contentDescription = "Edit Icon",
                   tint = Color.Blue,
                   modifier = Modifier.padding(16.dp)
                       .size(100.dp))
               Icon(imageVector = Icons.Default.Analytics,
                   contentDescription = "Edit Icon",
                   tint = Color.Blue,
                   modifier = Modifier.padding(16.dp)
                       .size(100.dp)) }
            Row { Icon(imageVector = Icons.Default.Edit,
                contentDescription = "Edit Icon",
                tint = Color.Blue,
                modifier = Modifier.padding(16.dp)
                    .size(100.dp))

                Icon(imageVector = Icons.Default.Star,
                    contentDescription = "Edit Icon",
                    tint = Color.Blue,
                    modifier = Modifier.padding(16.dp)
                        .size(100.dp))
                Icon(imageVector = Icons.Default.Stars,
                    contentDescription = "Edit Icon",
                    tint = Color.Blue,
                    modifier = Modifier.padding(16.dp)
                        .size(100.dp))

            }
            Row {
                Icon(imageVector =Icons.Default.Bathtub,
                contentDescription = "",
                tint = Color.Blue
                ,modifier = Modifier.padding(16.dp)
                .size(100.dp))
                Icon(imageVector =Icons.TwoTone.Stars,
                    contentDescription = "",
                    tint = Color.Blue
                    ,modifier = Modifier.padding(16.dp)
                        .size(100.dp))
            }

        }
    }
}
