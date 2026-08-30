package com.example.architecture_dependancy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.architecture_dependancy.presentation.navigation.AppNavigation
import com.example.architecture_dependancy.ui.theme.Architecture_DependancyTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Architecture_DependancyTheme {
                AppNavigation()
            }
        }
    }
}
