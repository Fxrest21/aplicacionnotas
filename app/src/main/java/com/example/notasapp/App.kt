package com.example.notasapp

import androidx.compose.runtime.Composable
import com.example.notasapp.ui.navigation.AppNavigation
import com.example.notasapp.ui.theme.NotasAppTheme

@Composable
fun App() {
    NotasAppTheme {
        AppNavigation()
    }
}