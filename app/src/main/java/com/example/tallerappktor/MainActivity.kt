package com.example.tallerappktor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.tallerappktor.UI.screen.PostScreen
import com.example.tallerappktor.UI.theme.TallerAppKtorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TallerAppKtorTheme {
                PostScreen()
            }
        }
    }
}
