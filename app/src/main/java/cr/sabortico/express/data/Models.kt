package cr.sabortico.express.data

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Int,
    val emoji: String,
    val category: String
)

data class CartItem(val product: Product, val quantity: Int) {
    val total: Int get() = product.price * quantity
}

data class DeliveryLocation(
    val address: String = "",
    val reference: String = "",
    val latitude: Double? = null,
    val longitude: Double? = null
)

enum class PaymentMethod(val label: String) {
    CARD("Tarjeta"),
    SINPE("SINPE Móvil")
}

data class Order(
    val number: String,
    val dateText: String,
    val items: List<CartItem>,
    val subtotal: Int,
    val deliveryFee: Int,
    val total: Int,
    val location: DeliveryLocation,
    val paymentMethod: PaymentMethod,
    val paymentReference: String,
    val authCode: String
)
