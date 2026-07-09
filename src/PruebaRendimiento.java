import java.util.List;

/**
 * Arnés de prueba de rendimiento por consola.
 *
 * Ejecuta ambos algoritmos de CalculadoraPrimos con distintos tamaños de
 * entrada y mide tiempo de ejecución (System.nanoTime) y memoria aproximada
 * (Runtime.getRuntime()). Esta clase reproduce, en modo texto, el mismo tipo
 * de medición que se observaría en VisualVM (pestañas Monitor y Profiler),
 * y permite generar datos reales (no simulados) para el informe, incluso en
 * entornos sin interfaz gráfica.
 */
public class PruebaRendimiento {

    public static void main(String[] argumentos) {
        int[] tamanosDePrueba = {100_000, 500_000, 1_000_000, 2_000_000};
        CalculadoraPrimos calculadoraPrimos = new CalculadoraPrimos();

        System.out.println("=== Prueba de rendimiento: Analizador de Números Primos ===");
        System.out.printf("%-12s | %-22s | %14s | %14s | %12s%n",
                "Límite N", "Algoritmo", "Tiempo (ms)", "Memoria (MB)", "Primos");
        System.out.println("-".repeat(85));

        for (int limite : tamanosDePrueba) {
            medirAlgoritmo(calculadoraPrimos, limite, false);
            medirAlgoritmo(calculadoraPrimos, limite, true);
        }
    }

    private static void medirAlgoritmo(CalculadoraPrimos calculadoraPrimos, int limite, boolean usarCriba) {
        Runtime tiempoDeEjecucion = Runtime.getRuntime();
        tiempoDeEjecucion.gc();
        long memoriaAntes = tiempoDeEjecucion.totalMemory() - tiempoDeEjecucion.freeMemory();

        long tiempoInicio = System.nanoTime();
        List<Integer> primosEncontrados = usarCriba
                ? calculadoraPrimos.cribaDeEratostenes(limite)
                : calculadoraPrimos.metodoIngenuo(limite);
        long tiempoFin = System.nanoTime();

        long memoriaDespues = tiempoDeEjecucion.totalMemory() - tiempoDeEjecucion.freeMemory();
        double milisegundos = (tiempoFin - tiempoInicio) / 1_000_000.0;
        double memoriaUsadaMB = Math.max(0, (memoriaDespues - memoriaAntes)) / (1024.0 * 1024.0);

        System.out.printf("%-12d | %-22s | %14.3f | %14.2f | %12d%n",
                limite, usarCriba ? "Criba de Eratóstenes" : "Método ingenuo",
                milisegundos, memoriaUsadaMB, primosEncontrados.size());
    }
}
