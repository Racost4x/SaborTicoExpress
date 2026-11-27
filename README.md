# Sabor Tico Express

Aplicación Android de pedidos a domicilio para sodas costarricenses.
Proyecto Final · BISV-15 Desarrollo de Aplicaciones Móviles · Universidad San Marcos.

**Tecnologías:** Kotlin, Jetpack Compose (Material 3), Navigation Compose, ViewModel y
Google Play Services Location (GPS, sin API key).

## Cómo abrirla
1. Instalar Android Studio (versión reciente, con JDK 17).
2. `File > Open` y elegir la carpeta `SaborTicoExpress`.
3. Esperar el *Gradle Sync* (descarga Gradle 8.9 y las dependencias; requiere internet).
4. Elegir un emulador (API 24 o superior) o un teléfono físico y presionar **Run**.

## Flujo y relación con la rúbrica
| Criterio | Pantalla | Archivo |
|---|---|---|
| Venta de productos | Menú con 4 categorías (Platos fuertes, Desayunos, Bebidas, Postres) y 13 productos | `ui/screens/MenuScreen.kt` |
| Carrito de compras | Cantidades, quitar productos, subtotal, envío y total | `ui/screens/CartScreen.kt` |
| Ubicación | GPS real + dirección editable + referencias + "Ver mapa" | `ui/screens/LocationScreen.kt` |
| Pago | Tarjeta (validación Luhn, vencimiento, CVV) o SINPE Móvil, simulado | `ui/screens/PaymentScreen.kt` |
| Confirmación de pago | Comprobante con número de pedido, autorización, detalle y opción de compartir | `ui/screens/ConfirmationScreen.kt` |

El estado del pedido (carrito, ubicación y comprobante) vive en `ui/OrderViewModel.kt`.
Los productos están en `data/MenuData.kt`. La navegación está en `ui/AppNav.kt`.

## Cómo probar
- **Ubicación en el emulador:** en `Extended controls (…) > Location` fijar un punto y
  presionar *Send*; luego tocar "Usar mi ubicación actual" y aceptar el permiso.
  Si el emulador no devuelve dirección, escribirla manualmente.
- **Pago simulado:** tarjeta `4242 4242 4242 4242`, vencimiento `12/30`, CVV `123`.
  También se puede usar SINPE Móvil con cualquier número de 8 dígitos.
- No se realiza ningún cobro real.

## Estructura
```
app/src/main/java/cr/sabortico/express/
├── MainActivity.kt
├── data/        Models.kt, MenuData.kt, Format.kt
└── ui/          AppNav.kt, OrderViewModel.kt, theme/, screens/
```
