# DI · 2.º DAM · Mini examen práctico

Una práctica con **los mismos bloques que el examen práctico**, pero de **la mitad de tamaño** (unos 90 minutos). Sirve para entrenar el formato del examen con componentes distintos: `Checkbox`, `Slider`, `Switch` y `FilterChip`.

## Bloques

| Bloque | Qué hay que hacer | Puntos | Tiempo orientativo | Proyecto |
|---|---|---|---|---|
| A | Lectura de código: 3 preguntas | 1,5 | 15 min | `BloqueA/` |
| B | Depuración: 4 errores | 1,5 (+0,1 extra) | 15 min | `BloqueB/` |
| C | Traducción de XML a Compose | 1 | 10 min | `BloqueC/` |
| D | Componentes propios: 2 componentes | 3,2 | 25 min | `BloqueDE/` |
| E | Pantalla completa con los componentes de D | 2,3 | 20 min | `BloqueDE/` |
| F | Justifica tu código: 2 preguntas | 0,5 | 5 min | `BloqueDE/` |

**Total: 10 puntos.**

## Cómo abrirlo

Este repositorio tiene **4 proyectos de Android Studio**, uno por carpeta. Se abren por separado:

1. Clona el repositorio:

   ```bash
   git clone https://github.com/IsmaelAndroid/DI-MiniExamen-Practica.git
   ```

2. En Android Studio: **File → Open** y elige **la carpeta del bloque** (por ejemplo, `BloqueA`), no la carpeta de todo el repositorio.

Los enunciados están dentro del código, en `app/src/main/java/es/dam/<bloque>/`. Cada proyecto tiene un menú para ejecutar lo que has hecho.

| Proyecto   | Ficheros                                                                                                             |
| ---------- | -------------------------------------------------------------------------------------------------------------------- |
| `BloqueA`  | `A1Pizza.kt`, `A2Generos.kt`, `A3Volumen.kt`                                                                         |
| `BloqueB`  | `B1Ajustes.kt`                                                                                                       |
| `BloqueC`  | `C1Traduccion.kt` y el layout `res/layout/ajustes_notificaciones.xml`                                                |
| `BloqueDE` | `Datos.kt` (ya hecho), `D1SelectorAtributo.kt`, `D2CasillaHabilidad.kt`, `E1PantallaPersonaje.kt` y `F_Justifica.kt` |

## Cómo trabajar

- **Bloques A y B:** primero responde **sin ejecutar nada**, como en el examen, que es en papel. Después ejecuta para comprobarlo. En el bloque B, todos los errores compilan, pero en el examen también puede haber errores que no compilan.
- **Bloques C, D y E:** escribe el código donde pone `✍`. La pantalla de E usa los componentes de D, así que haz D primero.
- **Bloque F:** responde sobre tu propio código de D y E.

## Requisitos

- Android Studio con el SDK 37
- Gradle 9.6 (va incluido en el wrapper de cada proyecto)
- `minSdk` 24
