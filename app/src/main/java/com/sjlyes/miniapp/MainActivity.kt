package com.sjlyes.miniapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sjlyes.miniapp.navigation.MiniAppNavHost
import com.sjlyes.miniapp.ui.theme.MiniAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiniAppTheme {
                MiniAppNavHost()
            }
        }
    }
}
