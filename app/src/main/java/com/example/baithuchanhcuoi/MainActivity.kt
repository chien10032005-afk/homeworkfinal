package com.example.baithuchanhcuoi


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dataStore = ThemeDataStore(this)
        val viewModel = ThemeViewModel(dataStore)

        setContent {

            val theme by viewModel.theme.collectAsState()

            val backgroundColor = when (theme) {
                0 -> Color(0xFFFFFFFF)
                1 -> Color(0xFF000000)
                2 -> Color(0xFFE91E63)
                3 -> Color(0xFF42A5F5)
                else -> Color.White
            }

            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .background(backgroundColor)
                    .fillMaxSize()
            ) {
                ThemeScreen(viewModel)
            }
        }
    }
}
