package com.example.componentsjetpackcompose.components
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckBoxScreen(navController: NavHostController) {
    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            navigationIcon = {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(imageVector = Icons.Default.ArrowBack,contentDescription = "Back Icon")
                }
            },
            title = { Text("CheckBox Screen") }
        )
    }) {
            innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            var check by rememberSaveable {
                mutableStateOf(false)
            }
            Checkbox(checked = check
                ,onCheckedChange = {check = it}
            , colors = CheckboxDefaults.colors(
                checkedColor = Color.Green,
                uncheckedColor = Color.Red,
                checkmarkColor = Color.White
            ))
            HorizontalDivider()
            var check2 by rememberSaveable {
                mutableStateOf(false)
            }
            Row (modifier = Modifier
                .clickable(onClick = { check2 = !check2 })
                .padding(16.dp)
                .fillMaxWidth()


                ,verticalAlignment = Alignment.CenterVertically)
            {
                Checkbox(
                    checked = check2,
                    onCheckedChange = null,
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color.Green,
                        uncheckedColor = Color.Red,
                        checkmarkColor = Color.White
                    ),
                    //para modificar el tamaño se debe hacer tanto size como scale
                    //ya que size solo modifica el contenedor y scale el tamaño del checkbox en si
                    modifier = Modifier.size(50.dp)
                        .scale(2f))
                Text("CheckBox con Row",modifier = Modifier.padding(start = 8.dp))
            }



        }


    }
}
