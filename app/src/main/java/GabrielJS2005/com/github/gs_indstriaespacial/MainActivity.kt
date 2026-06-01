package GabrielJS2005.com.github.gs_indstriaespacial

import GabrielJS2005.com.github.gs_indstriaespacial.navigation.AegisNavHost
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme { // Aqui você pode envolver no tema que desejar (ex: AegisOrbitTheme)
                AegisNavHost()
            }
        }
    }
}