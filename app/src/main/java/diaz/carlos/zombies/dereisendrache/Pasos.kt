package diaz.carlos.zombies.dereisendrache

data class Pasos(
    val titular: String,
    val description: String,
    val imagenRes: List<Int> = emptyList()
)