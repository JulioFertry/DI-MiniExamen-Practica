package es.dam.bloquec

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE C · TRADUCCIÓN A JETPACK COMPOSE                       (1 punto)
 *  C.1 · De layout XML a Compose
 * ════════════════════════════════════════════════════════════════════
 *
 *  Escribe el código Compose equivalente a este layout. También lo tienes
 *  en res/layout/ajustes_notificaciones.xml (pestaña "Design" para verlo).
 *
 *  <LinearLayout
 *      android:orientation="vertical"
 *      android:padding="24dp">
 *
 *      <TextView
 *          android:text="Ajustes de notificaciones"
 *          android:textSize="22sp"
 *          android:textStyle="bold" />
 *
 *      <CheckBox
 *          android:id="@+id/chkAvisos"
 *          android:text="Recibir avisos"
 *          android:checked="true" />
 *
 *      <SeekBar
 *          android:id="@+id/seekVolumen"
 *          android:max="10"
 *          android:progress="5" />
 *  </LinearLayout>
 *
 *  Condiciones:
 *  - La casilla y la barra TIENEN QUE FUNCIONAR: el usuario puede marcar y
 *    desmarcar la casilla y mover la barra.
 *  - La barra va de 0 a 10, de uno en uno, y empieza en 5.
 *
 *  Además, explica en dos o tres líneas: en XML, el CheckBox y la SeekBar
 *  recuerdan SOLOS si están marcados o dónde está la barra. En Compose,
 *  ¿quién lo recuerda? ¿Qué has tenido que añadir en tu código y por qué?
 * ════════════════════════════════════════════════════════════════════
 */

@Composable
fun AjustesNotificaciones() {
    // ✍ Escribe aquí tu código Compose (borra esta línea de ejemplo)
    Text("Escribe aquí tu traducción a Compose")
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  EXPLICACIÓN
 * ────────────────────────────────────────────────────────────────────
 *
 *
 *
 * ────────────────────────────────────────────────────────────────────
 */
