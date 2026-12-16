# Batalla de Criaturas

Juego de combate por turnos en consola, hecho en Java como proyecto de primero de DAW (M3 Programación).

Tu criatura sube una torre de 3 pisos: en cada turno eliges un ataque, el ataque automático (el más fuerte) o una poción. Hay ventajas de tipo (fuego, agua, planta), golpes críticos, daño variable y barras de vida.

## Ejecutar

Necesitas JDK 17 o superior.

```bash
javac -encoding UTF-8 -d target/classes src/main/java/criaturas/JuegoCriaturas.java
java -cp target/classes criaturas.JuegoCriaturas
```

También se abre como proyecto Maven en NetBeans (`F6`).

## Qué practica

Funciones, `if` y `switch`, bucles `while`, `do-while` y `for` (también anidados), validación de entrada, `Random`, `String` y arrays.

## Créditos

La plantilla (la estructura, el `main`, las partidas y los enunciados en los comentarios) es del profesorado del INS La Ferreria. Las funciones de los retos se completaron como ejercicio de clase.
