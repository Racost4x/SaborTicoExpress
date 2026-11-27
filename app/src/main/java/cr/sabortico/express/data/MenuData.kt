package cr.sabortico.express.data

object MenuData {

    val categories = listOf("Platos fuertes", "Desayunos", "Bebidas", "Postres")

    val products = listOf(
        // Platos fuertes
        Product(1, "Casado con pollo", "Arroz, frijoles, ensalada, plátano maduro y pollo a la plancha", 3500, "🍛", "Platos fuertes"),
        Product(2, "Casado con carne en salsa", "Arroz, frijoles, picadillo, ensalada y carne en salsa", 3800, "🥘", "Platos fuertes"),
        Product(3, "Arroz con pollo", "Arroz amarillo con pollo, vegetales y tortilla", 3200, "🍚", "Platos fuertes"),
        Product(4, "Sopa negra", "Sopa de frijoles negros con huevo duro y tortillas", 2800, "🍲", "Platos fuertes"),

        // Desayunos
        Product(5, "Gallo pinto tradicional", "Gallo pinto con huevo, natilla y plátano maduro", 2400, "🍳", "Desayunos"),
        Product(6, "Tortilla de queso con natilla", "Tortilla palmeada con queso derretido y natilla", 1800, "🫓", "Desayunos"),
        Product(7, "Pan casero con queso", "Pan recién horneado con queso fresco", 1500, "🥖", "Desayunos"),

        // Bebidas
        Product(8, "Café chorreado", "Café de altura preparado en chorreador", 1000, "☕", "Bebidas"),
        Product(9, "Refresco natural", "Fresco de frutas de temporada", 1300, "🥤", "Bebidas"),
        Product(10, "Agua dulce con limón", "Bebida tradicional caliente o fría", 1100, "🍋", "Bebidas"),

        // Postres
        Product(11, "Tres leches", "Porción de pastel tres leches", 1900, "🍰", "Postres"),
        Product(12, "Arroz con leche", "Postre cremoso con canela", 1500, "🍮", "Postres"),
        Product(13, "Flan de coco", "Flan casero con coco rallado", 1700, "🥥", "Postres")
    )
}
