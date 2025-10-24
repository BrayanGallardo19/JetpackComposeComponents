package com.example.componentsjetpackcompose.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RadioButtonScreen(navController: NavHostController) {
    Scaffold(topBar = {
        CenterAlignedTopAppBar(navigationIcon = {
            IconButton(onClick = {
                navController.popBackStack()
            }) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back Icon")
            }
        }, title = { Text("RadioButton Screen") })
    }) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            var selected by remember {
                mutableStateOf(0)
            }
            Row (modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween){
                RadioButton(selected = if (selected == 1) true else false, onClick = { selected = 1})

                Text("opcion 1", fontSize = 24.sp)


            }
            HorizontalDivider()
            Row (modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween){
                RadioButton(selected = if (selected == 2) true else false, onClick = { selected = 2})

                Text("opcion 2", fontSize = 24.sp)


            }
            HorizontalDivider()
            Row (modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween){
                RadioButton(selected = if (selected == 3) true else false, onClick = { selected = 3})

                Text("opcion 3", fontSize = 24.sp)


            }
            HorizontalDivider()
            Row (modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween){
                RadioButton(selected = if (selected == 4) true else false, onClick = { selected = 4})

                Text("opcion 4", fontSize = 24.sp)


            }

            Text(selected.toString(), fontSize = 24.sp, modifier = Modifier.padding(16.dp))
        }


    }
}
