package es.dam.bloquea

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE A · LECTURA DE CÓDIGO                    (1,5 puntos en total)
 *  A.1 · La pizzería                                              (0,5)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Indica QUÉ SE MUESTRA o QUÉ OCURRE y EXPLICA POR QUÉ.
 *  No basta con dar el resultado.
 *
 *  a) Nada más abrir la pantalla, ¿qué texto se ve abajo?
 *
 *  b) El usuario hace estas cuatro cosas, en este orden. Escribe el texto
 *     de abajo y qué casillas están marcadas después de cada una:
 *
 *       1. Marca "Piña".
 *       2. Marca "Bacon".
 *       3. Desmarca "Piña".
 *       4. Desmarca "Queso".
 *
 *  c) `precio` es una variable normal (sin `remember`). ¿Por qué aquí no
 *     da problemas y el precio sale siempre bien?
 *
 *  d) Si en el `when` intercambias las dos primeras ramas, ¿qué texto se
 *     ve en el paso 2? ¿Por qué?
 * ════════════════════════════════════════════════════════════════════
 */

@Composable
fun Pizzeria() {
    var queso by remember { mutableStateOf(false) }
    var pina by remember { mutableStateOf(false) }
    var bacon by remember { mutableStateOf(false) }

    var precio = 8
    if (queso) precio += 2
    if (pina) precio += 1
    if (bacon) precio += 3

    val extras = listOf(queso, pina, bacon).count { it }
    val mensaje = when {
        pina && bacon -> "Combinación polémica"
        extras >= 2 -> "Pizza completa"
        extras == 1 -> "Pizza con un extra"
        else -> "Pizza básica"
    }

    Column(Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = queso, onCheckedChange = { queso = it })
            Text("Queso +2 €")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = pina, onCheckedChange = { pina = it })
            Text("Piña +1 €")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = bacon,
                onCheckedChange = {
                    bacon = it
                    if (it) queso = true
                },
            )
            Text("Bacon +3 € (lleva queso)")
        }
        Text("$mensaje: $precio €")
    }
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  TUS RESPUESTAS
 * ────────────────────────────────────────────────────────────────────
 *  a)
 *
 *  b) 1.
 *     2.
 *     3.
 *     4.
 *
 *  c)
 *
 *
 *  d)
 *
 * ────────────────────────────────────────────────────────────────────
 */
