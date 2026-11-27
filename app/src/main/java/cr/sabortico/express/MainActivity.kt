package cr.sabortico.express

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import cr.sabortico.express.ui.AppNav
import cr.sabortico.express.ui.OrderViewModel
import cr.sabortico.express.ui.theme.SaborTicoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SaborTicoTheme {
                val vm: OrderViewModel = viewModel()
                AppNav(vm)
            }
        }
    }
}
