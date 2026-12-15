package es.dam.bloqueb

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE B · DEPURACIÓN                 (1,5 puntos + 0,1 extra)
 *  Ajustes de un videojuego
 * ════════════════════════════════════════════════════════════════════
 *
 *  Esta es la pantalla de ajustes de un videojuego. Así tiene que
 *  funcionar:
 *
 *  - Un interruptor "Música" que se enciende y se apaga al pulsarlo.
 *  - Un Slider de volumen del 0 al 10 que va DE UNO EN UNO (0, 1, 2…).
 *    Solo se puede mover si la música está encendida.
 *  - Debajo, "Volumen: N (nivel)", donde el nivel es:
 *      0 → Silencio · 1 a 3 → Bajo · 4 a 7 → Medio · 8 a 10 → Alto
 *  - La dificultad se elige entre "Fácil", "Normal" y "Difícil" (una
 *    sola). Debajo se ve "Dificultad: X".
 *
 *  El código tiene 4 ERRORES. Todos compilan, pero la app no hace lo que
 *  dice el enunciado. Por cada error: INDICA LA LÍNEA, EXPLICA QUÉ FALLA
 *  y ESCRIBE LA LÍNEA CORREGIDA.
 *  Cada error vale 0,4: si encuentras los 4 sumas 1,6.
 * ════════════════════════════════════════════════════════════════════
 */

val dificultades = listOf("Fácil", "Normal", "Difícil")

@Composable
fun AjustesJuego() {
    var musica by remember { mutableStateOf(true) }
    var volumen by remember { mutableFloatStateOf(5f) }
    var dificultad by remember { mutableStateOf("Normal") }

    val nivel = when {
        volumen == 0f -> "Silencio"
        volumen > 7f -> "Alto"
        volumen > 3f -> "Medio"
        else -> "Bajo"
    }

    Column(Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Música", Modifier.weight(1f))
            Switch(checked = musica, onCheckedChange = { musica = it })
        }
        Slider(
            value = volumen,
            onValueChange = { volumen = it },
            valueRange = 0f..10f,
            steps = 9,
            enabled = musica,
        )
        Text("Volumen: ${volumen.toInt()} ($nivel)")

        for (i in 0 until dificultades.size) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = dificultad == dificultades[i], onClick = { dificultad = dificultades[i] })
                Text(dificultades[i])
            }
        }
        Text("Dificultad: $dificultad")
    }
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  TUS RESPUESTAS
 * ────────────────────────────────────────────────────────────────────
 *  1) Líneas 54 y 55
 *     Qué falla: El when termina en el primer caso que coincide. Un volumen de 8, 9 o 10 también
 *      es mayor que 3, por lo que entra en "Medio" y nunca llega a "Alto".
 *     Líneas corregidas:
 *        volumen > 7f -> "Alto"
 *        volumen > 3f -> "Medio"
 *
 *  2) Línea 62
 *     Qué falla: El Switch no cambia nunca. it ya es el nuevo valor que va a tener el Switch, al
 *      poner !it se vuelve a guardar el valor que ya tenía musica.
 *     Línea corregida:
 *        Switch(checked = musica, onCheckedChange = { musica = it })
 *
 *  3) Línea 68
 *     Qué falla: El Slider no va de uno en uno. steps son los puntos intermedios, sin contar el 0
 *      ni el 10, con steps = 10 quedan 11 tramos con decimales y al usar toInt() se ven valores
 *      que no corresponden.
 *     Línea corregida:
 *        steps = 9
 *
 *  4) Línea 73
 *     Qué falla: El for se sale de la lista. 0..dificultades.size incluye el 3, pero la lista solo
 *      tiene las posiciones 0, 1 y 2, salta un IndexOutOfBoundsException y la app se cierra.
 *     Línea corregida:
 *        for (i in 0 until dificultades.size)
 * ────────────────────────────────────────────────────────────────────
 */
