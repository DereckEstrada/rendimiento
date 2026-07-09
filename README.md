# Analizador de Números Primos — Proyecto de prueba de rendimiento

Proyecto de escritorio en Java Swing creado para la práctica U3-S14 de
Verificación y Validación de Software (testing de rendimiento / performance).

## Estructura

```
src/
  Main.java              -> punto de entrada (lanza la ventana)
  VentanaPrincipal.java  -> interfaz gráfica (Swing)
  CalculadoraPrimos.java -> lógica de los dos algoritmos (método ingenuo y criba de Eratóstenes)
  PruebaRendimiento.java -> arnés de prueba por consola (sin interfaz gráfica)
```

## Cómo compilar y ejecutar

Necesitas un JDK 17 o superior instalado.

```bash
# Compilar
javac -d bin src/*.java

# Ejecutar la aplicación con interfaz gráfica
java -cp bin Main

# (Opcional) Ejecutar el arnés de prueba por consola, sin GUI
java -cp bin PruebaRendimiento
```

## Cómo aplicar VisualVM (para el video de la práctica)

1. Descarga VisualVM si no lo tienes: https://visualvm.github.io/ (a partir de JDK 9 ya no viene incluido en el JDK).
2. Ejecuta la aplicación con `java -cp bin Main` y déjala abierta.
3. Abre VisualVM. En el panel "Local" debería aparecer el proceso `Main`. Haz doble clic para abrirlo.
4. Pestaña **Monitor**: observa el uso de CPU, el heap y los hilos mientras usas la aplicación.
5. Pestaña **Profiler**: pulsa "CPU" para iniciar el profiling, luego en la aplicación pulsa
   "Ejecutar método ingenuo" con un límite grande (por ejemplo 2000000), espera a que termine,
   y detén el profiling para ver qué método consumió más tiempo (debería ser `esPrimo`).
6. Repite el paso 5 pulsando "Ejecutar criba de Eratóstenes" y compara los resultados.
7. Puedes guardar una captura ("Snapshot") del profiler para mostrarla como evidencia en el video.

## Nota

El código, los nombres de clases, métodos y variables están en español,
según lo solicitado en las instrucciones de la práctica.
