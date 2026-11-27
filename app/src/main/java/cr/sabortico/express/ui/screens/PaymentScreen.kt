@file:OptIn(ExperimentalMaterial3Api::class)

package cr.sabortico.express.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import cr.sabortico.express.data.PaymentMethod
import cr.sabortico.express.data.colones
import cr.sabortico.express.ui.OrderViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun PaymentScreen(vm: OrderViewModel, onBack: () -> Unit, onPaid: () -> Unit) {
    val scope = rememberCoroutineScope()

    var method by rememberSaveable { mutableStateOf(PaymentMethod.CARD) }
    var holder by rememberSaveable { mutableStateOf("") }
    var cardNumber by rememberSaveable { mutableStateOf("") }
    var expiry by rememberSaveable { mutableStateOf("") }
    var cvv by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var processing by remember { mutableStateOf(false) }

    val expiryMonth = expiry.take(2).toIntOrNull() ?: 0
    val cardValid = holder.isNotBlank() &&
        cardNumber.length == 16 && luhnValid(cardNumber) &&
        expiry.length == 4 && expiryMonth in 1..12 &&
        cvv.length == 3
    val sinpeValid = phone.length == 8
    val formValid = if (method == PaymentMethod.CARD) cardValid else sinpeValid

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pago") },
                navigationIcon = {
                    IconButton(onClick = onBack, enabled = !processing) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        },
        bottomBar = {
            Surface(tonalElevation = 3.dp) {
                Button(
                    onClick = {
                        processing = true
                        scope.launch {
                            delay(2000) // simula el procesamiento del pago
                            val reference = if (method == PaymentMethod.CARD) {
                                "Tarjeta **** " + cardNumber.takeLast(4)
                            } else {
                                "SINPE al " + phone
                            }
                            vm.placeOrder(method, reference)
                            processing = false
                            onPaid()
                        }
                    },
                    enabled = formValid && !processing && vm.items.isNotEmpty(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    if (processing) {
                        CircularProgressIndicator(
                            Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Text("Pagar ${colones(vm.total)}")
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    SummaryRow("Subtotal", colones(vm.subtotal))
                    SummaryRow("Envío", colones(vm.deliveryFee))
                    SummaryRow("Total a pagar", colones(vm.total), bold = true)
                }
            }

            Text("Método de pago", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PaymentMethod.values().forEach { option ->
                    FilterChip(
                        selected = method == option,
                        onClick = { method = option },
                        label = { Text(option.label) }
                    )
                }
            }

            if (method == PaymentMethod.CARD) {
                OutlinedTextField(
                    value = holder,
                    onValueChange = { holder = it },
                    label = { Text("Nombre en la tarjeta") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = cardNumber,
                    onValueChange = { cardNumber = it.filter(Char::isDigit).take(16) },
                    label = { Text("Número de tarjeta") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    visualTransformation = CardNumberTransformation,
                    isError = cardNumber.length == 16 && !luhnValid(cardNumber),
                    supportingText = {
                        if (cardNumber.length == 16 && !luhnValid(cardNumber)) Text("Número de tarjeta inválido")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = expiry,
                        onValueChange = { expiry = it.filter(Char::isDigit).take(4) },
                        label = { Text("Vence (MM/AA)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        visualTransformation = ExpiryTransformation,
                        isError = expiry.length == 4 && expiryMonth !in 1..12,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = cvv,
                        onValueChange = { cvv = it.filter(Char::isDigit).take(3) },
                        label = { Text("CVV") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.weight(1f)
                    )
                }
            } else {
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it.filter(Char::isDigit).take(8) },
                    label = { Text("Número SINPE Móvil (8 dígitos)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text("Pago simulado", fontWeight = FontWeight.Bold)
                    Text(
                        "No se realiza ningún cobro real. Tarjeta de prueba: 4242 4242 4242 4242, " +
                            "cualquier fecha válida (ej. 12/30) y cualquier CVV de 3 dígitos.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

/** Algoritmo de Luhn para validar el número de tarjeta. */
private fun luhnValid(number: String): Boolean {
    var sum = 0
    var alternate = false
    for (i in number.length - 1 downTo 0) {
        var digit = number[i] - '0'
        if (alternate) {
            digit *= 2
            if (digit > 9) digit -= 9
        }
        sum += digit
        alternate = !alternate
    }
    return sum % 10 == 0
}

private object CardNumberTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val raw = text.text.take(16)
        val formatted = raw.chunked(4).joinToString(" ")
        val mapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int =
                (if (offset <= 0) 0 else offset + (offset - 1) / 4).coerceAtMost(formatted.length)

            override fun transformedToOriginal(offset: Int): Int =
                (offset - offset / 5).coerceIn(0, raw.length)
        }
        return TransformedText(AnnotatedString(formatted), mapping)
    }
}

private object ExpiryTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val raw = text.text.take(4)
        val formatted = if (raw.length > 2) raw.substring(0, 2) + "/" + raw.substring(2) else raw
        val mapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int =
                (if (offset <= 2) offset else offset + 1).coerceAtMost(formatted.length)

            override fun transformedToOriginal(offset: Int): Int =
                (if (offset <= 2) offset else offset - 1).coerceIn(0, raw.length)
        }
        return TransformedText(AnnotatedString(formatted), mapping)
    }
}
