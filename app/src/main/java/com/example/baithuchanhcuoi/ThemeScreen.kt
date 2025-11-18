package com.example.baithuchanhcuoi


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ThemeScreen(viewModel: ThemeViewModel) {

    val selectedTheme by viewModel.theme.collectAsState()

    var newTheme by remember { mutableIntStateOf(selectedTheme) }

    val colors = listOf(
        Color(0xFF4DA8DA), // xanh nhạt
        Color(0xFFE91E63), // hồng
        Color(0xFF000000), // đen
        Color(0xFF42A5F5)  // xanh dương
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Setting", Modifier.padding(bottom = 20.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            colors.forEachIndexed { index, color ->

                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(color, CircleShape)
                        .clickable { newTheme = index }
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = { viewModel.saveTheme(newTheme) }) {
            Text("Apply")
        }
    }
}
