class Libro(
    val titulo: String,
    val autor: String,
    val añoPublicacion: Int
) {
    fun mostrarInformacion() {
        println("\"$titulo\" - $autor ($añoPublicacion)")
    }
}

fun main() {
    val libros = listOf(
        Libro("Clean Code", "Robert C. Martin", 2008),
        Libro("The Pragmatic Programmer", "Andrew Hunt", 1999),
        Libro("Kotlin in Action", "Dmitry Jemerov", 2017),
        Libro("Design Patterns", "Gang of Four", 1994)
    )
    libros.forEach { it.mostrarInformacion() }
}