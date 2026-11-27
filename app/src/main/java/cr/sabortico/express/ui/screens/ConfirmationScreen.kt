@file:OptIn(ExperimentalMaterial3Api::class)

package cr.sabortico.express.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cr.sabortico.express.data.Order
import cr.sabortico.express.data.colones
import cr.sabortico.express.ui.OrderViewModel

@Composable
fun ConfirmationScreen(vm: OrderViewModel, onNewOrder: () -> Unit) {
    val context = LocalContext.current
    val order = vm.lastOrder

    BackHandler { onNewOrder() }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Confirmación de pago") }) }
    ) { padding ->
        if (order == null) {
            Column(
                Modifier.padding(padding).padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("No hay un pedido reciente.")
                Button(onClick = onNewOrder) { Text("Volver al menú") }
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                Icons.Default.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(72.dp)
            )
            Text("¡Pago aprobado!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Tu pedido está en preparación.", style = MaterialTheme.typography.bodyMedium)

            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Comprobante de pago", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    InfoRow("N.º de pedido", order.number)
                    InfoRow("Fecha", order.dateText)
                    InfoRow("Autorización", order.authCode)
                    InfoRow("Método", order.paymentMethod.label)
                    InfoRow("Detalle", order.paymentReference)
                    HorizontalDivider()
                    order.items.forEach { item ->
                        InfoRow("${item.quantity} × ${item.product.name}", colones(item.total))
                    }
                    HorizontalDivider()
                    InfoRow("Subtotal", colones(order.subtotal))
                    InfoRow("Envío", colones(order.deliveryFee))
                    InfoRow("Total pagado", colones(order.total), bold = true)
                    HorizontalDivider()
                    Text("Entrega en:", fontWeight = FontWeight.SemiBold)
                    Text(order.location.address)
                    if (order.location.reference.isNotBlank()) {
                        Text("Ref.: ${order.location.reference}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            OutlinedButton(
                onClick = {
                    val send = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, receiptText(order))
                    }
                    context.startActivity(Intent.createChooser(send, "Compartir comprobante"))
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Compartir comprobante") }

            Button(onClick = onNewOrder, modifier = Modifier.fillMaxWidth()) {
                Text("Hacer un nuevo pedido")
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String, bold: Boolean = false) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, modifier = Modifier.weight(1f), fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal)
        Text(value, fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal)
    }
}

private fun receiptText(order: Order): String = buildString {
    appendLine("Sabor Tico Express - Comprobante de pago")
    appendLine("Pedido: ${order.number}")
    appendLine("Fecha: ${order.dateText}")
    appendLine("Autorización: ${order.authCode}")
    appendLine("Método: ${order.paymentMethod.label} (${order.paymentReference})")
    appendLine()
    order.items.forEach { appendLine("${it.quantity} x ${it.product.name}: ${colones(it.total)}") }
    appendLine()
    appendLine("Subtotal: ${colones(order.subtotal)}")
    appendLine("Envío: ${colones(order.deliveryFee)}")
    appendLine("Total: ${colones(order.total)}")
    appendLine()
    appendLine("Entrega: ${order.location.address}")
    if (order.location.reference.isNotBlank()) appendLine("Ref.: ${order.location.reference}")
}
