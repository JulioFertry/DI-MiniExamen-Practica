package es.dam.bloquede

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE D · COMPONENTES PROPIOS                       (3,2 puntos)
 *  D.1 · SelectorAtributo                                        (1,6)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Crea un componente para elegir el valor de UN atributo del personaje:
 *
 *     Fuerza                                   Medio
 *     ─────────────────────●──────────────────────
 *     ■ ■ ■ ■ ■ □ □ □ □ □
 *
 *  a) La cabecera ya está escrita, pero le faltan palabras. Completa cada
 *     hueco (______) y escríbela debajo, ya completa:
 *
 *     @Composable
 *     fun SelectorAtributo(
 *         nombre: ______,                     // "Fuerza", "Magia"…
 *         valor: ______,                      // el valor actual, de 0 al máximo
 *         onValorCambiado: (______) -> ______,// avisa del nuevo valor
 *         modifier: Modifier = ______,
 *         maximo: Int = ______,               // por defecto, 10
 *     ) {
 *
 *  b) Escribe el contenido del componente:
 *
 *     1. El valor NO se guarda dentro del componente: cuando el usuario
 *        mueve el Slider, el componente lo avisa con `onValorCambiado`
 *        (con un número ENTERO).
 *     2. Arriba, el nombre a la izquierda y el nivel a la derecha:
 *          - de 0 a 3   → "Bajo",  en el color de error del tema
 *          - de 4 a 7   → "Medio", en el color normal del texto
 *          - de 8 en adelante → "Alto", en el color principal del tema
 *     3. Un Slider de 0 al máximo que va DE UNO EN UNO.
 *     4. Debajo, una fila con tantos cuadrados como `maximo`: los que van
 *        hasta `valor` salen RELLENOS (■) y el resto VACÍOS (□).
 *        Tienes que pintarla con un BUCLE `for`.
 *     5. El `modifier` se aplica al contenedor de fuera.
 *
 *  Pista: un Slider trabaja con Float. Para pasar de Float a Int, usa
 *  `roundToInt()`; de Int a Float, `toFloat()`.
 * ════════════════════════════════════════════════════════════════════
 */

// ✍ a) Cabecera completa y b) contenido del componente:

