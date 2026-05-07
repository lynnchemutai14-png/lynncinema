package com.lynn.cinemaxx

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.lynn.cinemaxx.navigations.AppNavHost
import com.lynn.cinemaxx.ui.theme.CinemaxxTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CinemaxxTheme {
                AppNavHost()
            }
        }
    }
}
