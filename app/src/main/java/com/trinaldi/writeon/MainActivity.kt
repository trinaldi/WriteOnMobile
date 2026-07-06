package com.trinaldi.writeon


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import com.trinaldi.writeon.ui.navigation.NavGraph
import com.trinaldi.writeon.ui.theme.WriteOnTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WriteOnTheme(darkTheme = true) {
                Surface {
                    NavGraph()
                }
            }
        }
    }
}
