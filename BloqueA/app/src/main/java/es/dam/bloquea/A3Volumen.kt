package es.dam.bloquea

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE A · LECTURA DE CÓDIGO
 *  A.3 · Control de volumen                                       (0,5)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Dos versiones del mismo componente: un control de volumen con una
 *  casilla de "Silencio". La V1 está MAL HECHA y la V2 está BIEN HECHA.
 *  Lo que se quiere es que:
 *    - se vea UN SOLO mensaje según el volumen,
 *    - con "Silencio" marcado, el Slider no se pueda mover y el mensaje
 *      sea "Silenciado".
 *
 *  a) Con la V1, el usuario sube el volumen a 90 y después marca
 *     "Silencio". ¿Qué mensajes se ven tras cada paso? ¿Qué hace la
 *     casilla? ¿Cómo lo resuelve la V2?
 *
 *  b) Señala OTROS TRES DEFECTOS de la V1. Para cada uno, explica qué
 *     problema causa y qué parte de la V2 lo resuelve.
 * ════════════════════════════════════════════════════════════════════
 */

// ───────────────────────── Versión 1 · mal hecha ─────────────────────────

@Composable
fun ControlVolumenV1(volumen: MutableState<Float>) {
    var silencio by remember { mutableStateOf(false) }

    Column(Modifier.padding(16.dp)) {
        Slider(value = volumen.value, onValueChange = { volumen.value = it }, valueRange = 0f..100f)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = silencio, onCheckedChange = { silencio = it })
            Text("Silencio")
        }
        if (volumen.value > 80) Text("¡Cuidado con tus oídos!")
        if (volumen.value > 50) Text("Volumen alto")
        if (volumen.value <= 50) Text("Volumen normal")
    }
}

// ───────────────────────── Versión 2 · bien hecha ────────────────────────

@Composable
fun ControlVolumenV2(
    volumen: Float,
    onVolumenCambiado: (Float) -> Unit,
    silencio: Boolean,
    onSilencioCambiado: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    maximo: Float = 100f,
) {
    Column(modifier) {
        Slider(
            value = volumen,
            onValueChange = onVolumenCambiado,
            valueRange = 0f..maximo,
            enabled = !silencio,
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = silencio, onCheckedChange = onSilencioCambiado)
            Text("Silencio")
        }
        Text(
            when {
                silencio -> "Silenciado"
                volumen > maximo * 0.8f -> "¡Cuidado con tus oídos!"
                volumen > maximo / 2 -> "Volumen alto"
                else -> "Volumen normal"
            }
        )
    }
}

// ───────────────────────── Uso en una pantalla ───────────────────────────

@Composable
fun PantallaVolumen() {
    // Con la V1, la pantalla tiene que guardar el volumen como MutableState
    val vol1 = remember { mutableStateOf(30f) }

    // Con la V2, la pantalla guarda los datos como quiera
    var vol2 by remember { mutableStateOf(30f) }
    var mudo by remember { mutableStateOf(false) }

    Column {
        Text("Versión 1", Modifier.padding(start = 16.dp, top = 8.dp))
        ControlVolumenV1(vol1)
        HorizontalDivider()
        Text("Versión 2", Modifier.padding(start = 16.dp, top = 8.dp))
        ControlVolumenV2(
            volumen = vol2,
            onVolumenCambiado = { vol2 = it },
            silencio = mudo,
            onSilencioCambiado = { mudo = it },
            modifier = Modifier.padding(16.dp),
        )
    }
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  TUS RESPUESTAS
 * ────────────────────────────────────────────────────────────────────
 *  a) Volumen a 90:
 *     Marca "Silencio":
 *     ¿Qué hace la casilla?
 *     ¿Cómo lo resuelve la V2?
 *
 *  b) Defecto 1:
 *        Problema:
 *        Lo resuelve en la V2:
 *
 *     Defecto 2:
 *        Problema:
 *        Lo resuelve en la V2:
 *
 *     Defecto 3:
 *        Problema:
 *        Lo resuelve en la V2:
 * ────────────────────────────────────────────────────────────────────
 */
