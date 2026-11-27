package cr.sabortico.express.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import cr.sabortico.express.data.CartItem
import cr.sabortico.express.data.DeliveryLocation
import cr.sabortico.express.data.Order
import cr.sabortico.express.data.PaymentMethod
import cr.sabortico.express.data.Product
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class OrderViewModel : ViewModel() {

    companion object {
        const val DELIVERY_FEE = 1500
    }

    var items by mutableStateOf(listOf<CartItem>())
        private set

    var location by mutableStateOf(DeliveryLocation())
        private set

    var lastOrder by mutableStateOf<Order?>(null)
        private set

    val itemCount: Int get() = items.sumOf { it.quantity }
    val subtotal: Int get() = items.sumOf { it.total }
    val deliveryFee: Int get() = if (items.isEmpty()) 0 else DELIVERY_FEE
    val total: Int get() = subtotal + deliveryFee

    fun quantityOf(product: Product): Int =
        items.firstOrNull { it.product.id == product.id }?.quantity ?: 0

    fun add(product: Product) {
        val existing = items.firstOrNull { it.product.id == product.id }
        items = if (existing == null) {
            items + CartItem(product, 1)
        } else {
            items.map {
                if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it
            }
        }
    }

    fun decrease(product: Product) {
        items = items.mapNotNull {
            if (it.product.id == product.id) {
                if (it.quantity <= 1) null else it.copy(quantity = it.quantity - 1)
            } else it
        }
    }

    fun remove(product: Product) {
        items = items.filter { it.product.id != product.id }
    }

    fun updateLocation(newLocation: DeliveryLocation) {
        location = newLocation
    }

    /** Simula el pago aprobado, genera el comprobante y vacía el carrito. */
    fun placeOrder(method: PaymentMethod, paymentReference: String): Order {
        val formatter = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.forLanguageTag("es-CR"))
        val order = Order(
            number = "STE-" + (100000..999999).random(),
            dateText = formatter.format(Date()),
            items = items,
            subtotal = subtotal,
            deliveryFee = deliveryFee,
            total = total,
            location = location,
            paymentMethod = method,
            paymentReference = paymentReference,
            authCode = (100000..999999).random().toString()
        )
        lastOrder = order
        items = emptyList()
        return order
    }

    fun startNewOrder() {
        lastOrder = null
    }
}
