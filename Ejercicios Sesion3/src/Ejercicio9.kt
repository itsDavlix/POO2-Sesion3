open class Persona(
    val nombre: String,
    val edad: Int
) {
    open fun mostrarInfo() = println("Nombre: $nombre | Edad: $edad")
}

class Docente(
    nombre: String, edad: Int,
    val especialidad: String
) : Persona(nombre, edad) {
    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Especialidad: $especialidad")
    }
}

class estudiante(
    nombre: String, edad: Int,
    val carnet: String
) : Persona(nombre, edad) {
    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Carnet: $carnet")
    }
}

fun main() {
    val docente = Docente("Dr. Ruiz", 45, "Programación")
    val est = estudiante("Sofía Vega", 20, "2024-088")
    docente.mostrarInfo(); est.mostrarInfo()
}