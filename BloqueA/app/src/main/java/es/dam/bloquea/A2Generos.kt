package es.dam.bloquea

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE A · LECTURA DE CÓDIGO
 *  A.2 · Filtro de géneros de películas                           (0,5)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Indica QUÉ SE MUESTRA o QUÉ OCURRE y EXPLICA POR QUÉ.
 *  No basta con dar el resultado.
 *
 *  a) Nada más abrir la pantalla: ¿qué chips están seleccionados, cuál
 *     NO se puede pulsar y qué texto se ve debajo? ¿Por qué?
 *
 *  b) El usuario pulsa, en este orden: Acción, Comedia, Terror y Acción.
 *     Después de cada pulsación, escribe qué chips están seleccionados y
 *     el texto de debajo.
 *
 *  c) Un compañero cambia el `||` de la línea del `enabled` por `&&`.
 *     Al abrir la pantalla, ¿qué chips se pueden pulsar? ¿Por qué?
 * ════════════════════════════════════════════════════════════════════
 */

@Composable
fun FiltroGeneros() {
    val generos = listOf("Acción", "Terror", "Comedia", "Drama")
    var elegidos by remember { mutableStateOf(setOf("Comedia")) }

    Column(Modifier.padding(16.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            for (g in generos) {
                FilterChip(
                    selected = g in elegidos,
                    onClick = { elegidos = if (g in elegidos) elegidos - g else elegidos + g },
                    label = { Text(g) },
                    enabled = g != "Terror" || "Comedia" !in elegidos,
                )
            }
        }
        Text(
            when (elegidos.size) {
                0 -> "Elige algún género"
                1 -> "Solo ${elegidos.first()}"
                else -> "${elegidos.size} géneros"
            }
        )
    }
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  TUS RESPUESTAS
 * ────────────────────────────────────────────────────────────────────
 *  a) Está seleccionado Comedia porque en la lista de elegidos aparece Comedia
 *      No se puede pulsar Terror porque pone que están enabled si el género es diferente
 *      de Terror o si Comedia no está en elegidos, pero Comedia está en elegidos
 *      El texto que aparece debajo es "Solo Comedia"
 *
 *  b) Acción: 2 géneros, aparecen seleccionados Acción y Comedia
 *     Comedia: Solo Acción, aparece seleccionado Acción
 *     Terror: 2 géneros, aparecen seleccionados Acción y Terror
 *     Acción: Solo Terror, aparece seleccionado Terror
 *
 *  c) No se podría pulsar ninguno, al tener && se tienen que cumplir ambas condiciones para que un
 *      género esté enabled, como la segunda condición siempre va a dar false porque Comedia si está
 *      en la lista de elegidos, ningún género se podría pulsar.
 *
 * ────────────────────────────────────────────────────────────────────
 */
