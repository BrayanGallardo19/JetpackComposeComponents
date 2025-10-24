package com.example.componentsjetpackcompose.components
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextFieldScreen(navController: NavHostController) {
    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            navigationIcon = {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(imageVector = Icons.Default.ArrowBack,contentDescription = "Back Icon")
                }
            },
            title = { Text("Text Fields") }
        )
    }) {
            innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            var text by remember {
                mutableStateOf("")
            }

            TextField(modifier = Modifier.padding(10.dp), value = text,onValueChange={text = it})

            HorizontalDivider()
            var text2 by remember {
                mutableStateOf("")
            }

            OutlinedTextField(modifier = Modifier.padding(10.dp)
                ,label = {Text("Ingresa tu nombre")}
                , value = text2,onValueChange={text2 = it}
            , singleLine = true
            , maxLines = 1)

            HorizontalDivider()
            var text3 by rememberSaveable {
                mutableStateOf("")
            }
            var showPassword by rememberSaveable {
                mutableStateOf(true)
            }
            OutlinedTextField(
                trailingIcon = {
                    IconButton(onClick = { showPassword = !showPassword }) {
                        if (showPassword)
                        Icon(
                            imageVector = Icons.Default.Visibility,
                            contentDescription = "Visibility Icon"
                        )
                        else
                            Icon(
                                imageVector = Icons.Default.VisibilityOff,
                                contentDescription = "Visibility Off Icon",
                            )
                    }
                },
                modifier = Modifier.padding(10.dp)
                ,label = {Text("Ingresa tu nombre")}
                , value = text3,onValueChange={text3 = it}
                , singleLine = true
                , maxLines = 1
            , visualTransformation = if (showPassword) PasswordVisualTransformation() else VisualTransformation.None
            )




        }
    }
}
