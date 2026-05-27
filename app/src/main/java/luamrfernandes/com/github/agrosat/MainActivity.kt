package luamrfernandes.com.github.agrosat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import luamrfernandes.com.github.agrosat.ui.theme.AgroSatTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgroSatTheme {
                AppNavigation()
            }
        }
    }
}
