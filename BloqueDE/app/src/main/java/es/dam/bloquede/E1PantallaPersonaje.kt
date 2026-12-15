package es.dam.bloquede

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE E · PANTALLA COMPLETA                         (2,3 puntos)
 *  E.1 · PantallaPersonaje
 * ════════════════════════════════════════════════════════════════════
 *
 *  Programa la pantalla para crear el personaje USANDO LOS COMPONENTES
 *  DE LA PARTE D. Usa los datos de Datos.kt.
 *
 *  El estado de la pantalla ya está decidido. Cópialo al principio:
 *
 *     // Valor de cada atributo, en el mismo orden que `atributos`
 *     val valores = remember { mutableStateListOf(5, 5, 5) }
 *     // Nombres de las habilidades marcadas
 *     var elegidas by remember { mutableStateOf(setOf<String>()) }
 *     // Mensaje que sale al crear el personaje ("" si todavía no)
 *     var mensaje by remember { mutableStateOf("") }
 *
 *  La pantalla tiene, de arriba abajo:
 *
 *  1. El título "Crea tu personaje".
 *
 *  2. Un SelectorAtributo por cada atributo, con un BUCLE `for`. Al
 *     moverlo, cambia su valor en `valores`.
 *
 *  3. "Puntos usados: X / 15" (X es la suma de los tres valores).
 *     Si X pasa de PUNTOS_MAXIMOS, debajo sale en el color de error:
 *     "Te has pasado N puntos" (N es lo que sobra).
 *
 *  4. Una CasillaHabilidad por cada habilidad, con un BUCLE `for`:
 *     - Está bloqueada si el atributo que pide está por debajo de su
 *       mínimo. Por ejemplo, "Bola de fuego" está bloqueada si Magia < 6.
 *     - Al marcarla, se añade a `elegidas`; al desmarcarla, se quita.
 *     - Como mucho se pueden marcar 2. Si ya hay 2, marcar otra no hace
 *       nada (desmarcar sí funciona).
 *
 *  5. "Clase sugerida: X", según el atributo MÁS ALTO:
 *       Fuerza → "Guerrero" · Agilidad → "Pícaro" · Magia → "Mago"
 *     Si hay empate en el valor más alto, "Aventurero".
 *
 *  6. Un botón "Crear personaje", activo solo si los puntos usados no
 *     pasan de PUNTOS_MAXIMOS Y hay al menos una habilidad marcada.
 *     Al pulsarlo, `mensaje` pasa a ser:
 *       "¡Personaje creado! Guerrero con Golpe brutal, Esquiva"
 *     (la clase sugerida y las habilidades marcadas, separadas por comas)
 *     y se muestra debajo del botón.
 *
 *  Pista: `lista.sum()`, `lista.max()`, `lista.count { … }`,
 *  `lista.indexOf(x)` y `elegidas.joinToString(", ")` te pueden ayudar.
 * ════════════════════════════════════════════════════════════════════
 */

@Composable
fun PantallaPersonaje() {
    // ✍ Escribe aquí tu pantalla (borra esta línea de ejemplo)
    Text("Escribe aquí la pantalla del personaje")
}
