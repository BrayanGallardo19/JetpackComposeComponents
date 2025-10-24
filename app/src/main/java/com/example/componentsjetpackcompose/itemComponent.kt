package com.example.componentsjetpackcompose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdsClick
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.SpaceBar
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SwitchLeft
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@Composable
fun ItemComponent(name: String, icon: ImageVector,modifier:Modifier){
    Row(modifier = modifier.fillMaxWidth()
        .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceBetween) {
        Row(){
            Icon(imageVector = icon, contentDescription = name)
            Text(text = name, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 12.dp))
        }
        Box(){
            Icon(imageVector = Icons.Default.KeyboardArrowRight, contentDescription = "Go to see the component")
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "Componentes") }
            )
        }
    ) { innerPadding ->

        Column(modifier = Modifier.padding(innerPadding)) {

            ItemComponent(
                "Text",
                Icons.Default.Edit,
                Modifier.clickable { navController.navigate("text") }
            )
            ItemComponent(
                "Icons",
                Icons.Default.Star,
                Modifier.clickable { navController.navigate("icon") }
            )
            ItemComponent(
                "Scrolls",
                Icons.Default.Gamepad,
                Modifier.clickable { navController.navigate("scroll") }
            )
            ItemComponent(
                "Buttons",
                Icons.Default.AdsClick,
                Modifier.clickable { navController.navigate("button") }
            )
            ItemComponent(
                "TextField",
                Icons.Default.SpaceBar,
                Modifier.clickable { navController.navigate("textfield") }
            )
            ItemComponent(
                "Checkbox",
                Icons.Default.CheckBox,
                Modifier.clickable { navController.navigate("checkbox") }
            )
            ItemComponent(
                "Switch",
                Icons.Default.SwitchLeft,
                Modifier.clickable { navController.navigate("switch") }
            )
            ItemComponent(
                "RadioButton",
                Icons.Default.RadioButtonChecked,
                Modifier.clickable { navController.navigate("radiobutton") }
            )
            ItemComponent(
                "Image",
                Icons.Default.Image,
                Modifier.clickable { navController.navigate("image") }
            )

        }
    }
}