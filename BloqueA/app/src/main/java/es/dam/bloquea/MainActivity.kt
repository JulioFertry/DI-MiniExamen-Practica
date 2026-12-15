package es.dam.bloquea

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Menú para ejecutar cada apartado. No hace falta tocar este fichero.

private val apartados: List<Pair<String, @Composable () -> Unit>> = listOf(
    "A.1 · La pizzería" to { Pizzeria() },
    "A.2 · Filtro de géneros" to { FiltroGeneros() },
    "A.3 · Control de volumen" to { PantallaVolumen() },
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MaterialTheme { Menu() } }
    }
}

@Composable
fun Menu() {
    var actual by rememberSaveable { mutableIntStateOf(-1) }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding()) {
            if (actual == -1) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Bloque A · Lectura de código", style = MaterialTheme.typography.headlineSmall)
                    apartados.forEachIndexed { i, (titulo, _) ->
                        FilledTonalButton(onClick = { actual = i }, Modifier.fillMaxWidth()) { Text(titulo) }
                    }
                }
            } else {
                BackHandler { actual = -1 }
                TextButton(onClick = { actual = -1 }) { Text("← Volver") }
                Column(Modifier.verticalScroll(rememberScrollState())) { apartados[actual].second() }
            }
        }
    }
}
