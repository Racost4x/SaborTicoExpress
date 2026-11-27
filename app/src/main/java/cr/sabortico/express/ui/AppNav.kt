package cr.sabortico.express.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import cr.sabortico.express.ui.screens.CartScreen
import cr.sabortico.express.ui.screens.ConfirmationScreen
import cr.sabortico.express.ui.screens.LocationScreen
import cr.sabortico.express.ui.screens.MenuScreen
import cr.sabortico.express.ui.screens.PaymentScreen

object Routes {
    const val MENU = "menu"
    const val CART = "cart"
    const val LOCATION = "location"
    const val PAYMENT = "payment"
    const val CONFIRMATION = "confirmation"
}

@Composable
fun AppNav(vm: OrderViewModel) {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Routes.MENU) {
        composable(Routes.MENU) {
            MenuScreen(vm = vm, onOpenCart = { nav.navigate(Routes.CART) })
        }
        composable(Routes.CART) {
            CartScreen(
                vm = vm,
                onBack = { nav.popBackStack() },
                onContinue = { nav.navigate(Routes.LOCATION) }
            )
        }
        composable(Routes.LOCATION) {
            LocationScreen(
                vm = vm,
                onBack = { nav.popBackStack() },
                onContinue = { nav.navigate(Routes.PAYMENT) }
            )
        }
        composable(Routes.PAYMENT) {
            PaymentScreen(
                vm = vm,
                onBack = { nav.popBackStack() },
                onPaid = {
                    nav.navigate(Routes.CONFIRMATION) {
                        popUpTo(Routes.MENU) { inclusive = false }
                    }
                }
            )
        }
        composable(Routes.CONFIRMATION) {
            ConfirmationScreen(
                vm = vm,
                onNewOrder = {
                    vm.startNewOrder()
                    nav.navigate(Routes.MENU) {
                        popUpTo(Routes.MENU) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
