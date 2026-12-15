package es.dam.bloquede

/*
 * ════════════════════════════════════════════════════════════════════
 *  DATOS DE LA APP · YA ESTÁN HECHOS, NO LOS MODIFIQUES
 * ════════════════════════════════════════════════════════════════════
 *
 *  Vas a programar la pantalla para CREAR UN PERSONAJE de un juego de rol.
 *  El personaje tiene tres atributos (Fuerza, Agilidad y Magia) que van
 *  de 0 a 10, y puede aprender habilidades. Cada habilidad pide un mínimo
 *  en uno de los atributos.
 */

/** Una habilidad: su nombre, el atributo que pide y el mínimo que pide. */
data class Habilidad(val nombre: String, val atributo: String, val minimo: Int)

/** Los tres atributos, en este orden. */
val atributos = listOf("Fuerza", "Agilidad", "Magia")

/** Las habilidades que se pueden aprender. */
val habilidades = listOf(
    Habilidad("Golpe brutal", "Fuerza", 6),
    Habilidad("Esquiva", "Agilidad", 4),
    Habilidad("Bola de fuego", "Magia", 6),
    Habilidad("Curación", "Magia", 3),
)

/** Puntos que se pueden repartir entre los tres atributos. */
const val PUNTOS_MAXIMOS = 15
