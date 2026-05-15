// app/src/main/java/mx/edu/cetis24/scesa/MainActivity.kt
package mx.edu.cetis24.scesa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import mx.edu.cetis24.scesa.navigation.NavGraph
import mx.edu.cetis24.scesa.ui.theme.ScesaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScesaTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}
