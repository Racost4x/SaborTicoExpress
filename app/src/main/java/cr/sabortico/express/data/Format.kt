package cr.sabortico.express.data

import java.text.NumberFormat
import java.util.Locale

private val localeCR: Locale = Locale.forLanguageTag("es-CR")

fun colones(amount: Int): String {
    val number = NumberFormat.getIntegerInstance(localeCR).format(amount)
    return "₡$number"
}
