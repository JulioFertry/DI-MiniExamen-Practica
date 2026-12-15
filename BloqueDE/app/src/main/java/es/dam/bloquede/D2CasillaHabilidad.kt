package es.dam.bloquede

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE D · COMPONENTES PROPIOS
 *  D.2 · CasillaHabilidad                                        (1,6)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Crea un componente que muestre UNA habilidad (la `data class Habilidad`
 *  de Datos.kt) con una casilla para aprenderla. Tiene tres casos:
 *
 *     [✓]  **Bola de fuego**                              ← marcada
 *     [ ]  Esquiva                                        ← sin marcar
 *     [ ]  Golpe brutal        🔒 Requiere Fuerza 6       ← bloqueada
 *
 *  Cómo funciona:
 *
 *  1. Tú decides sus parámetros. Tiene que recibir la habilidad, si está
 *     marcada, un evento para avisar cuando el usuario marca o desmarca
 *     la casilla, el `modifier` y si está bloqueada (por defecto, NO).
 *  2. NO guarda estado propio: lo que se ve sale de los parámetros.
 *  3. Si está MARCADA, el nombre sale en negrita (FontWeight.Bold).
 *  4. Si está BLOQUEADA:
 *       - la casilla no se puede pulsar,
 *       - a la derecha aparece "🔒 Requiere <atributo> <mínimo>"
 *         (por ejemplo, "🔒 Requiere Fuerza 6") en el color de error del
 *         tema. Si no está bloqueada, ese texto NO aparece.
 *  5. El `modifier` se aplica a la fila.
 *
 *  Ejemplos de uso:
 *     CasillaHabilidad(habilidades[2], marcada = true, onMarcadaCambiada = { })
 *     CasillaHabilidad(habilidades[0], marcada = false, onMarcadaCambiada = { }, bloqueada = true)
 * ════════════════════════════════════════════════════════════════════
 */

// ✍ Escribe aquí el componente CasillaHabilidad:

