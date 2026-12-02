package com.baccaratai.live

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.baccaratai.live.ui.navigation.AppNavHost
import com.baccaratai.live.ui.theme.BaccaratTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BaccaratTheme {
                AppNavHost()
            }
        }
    }
}
