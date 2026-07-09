/**
 * Clase de lógica pura (sin interfaz gráfica) que implementa dos algoritmos
 * para encontrar números primos hasta un límite dado.
 *
 * Se separa de la interfaz Swing a propósito: esto permite ejecutar pruebas
 * de rendimiento (por consola o con VisualVM) sin necesidad de un entorno
 * gráfico, y es una buena práctica de diseño para la verificación y
 * validación de software (separación de responsabilidades).
 */
import java.util.ArrayList;
import java.util.List;

public class CalculadoraPrimos {

    /**
     * Método ingenuo (fuerza bruta): recorre cada número desde 2 hasta el
     * límite y comprueba su primalidad probando divisores hasta la raíz
     * cuadrada. Complejidad aproximada: O(n * sqrt(n)).
     */
    public List<Integer> metodoIngenuo(int limite) {
        List<Integer> numerosPrimos = new ArrayList<>();
        for (int numeroActual = 2; numeroActual <= limite; numeroActual++) {
            if (esPrimo(numeroActual)) {
                numerosPrimos.add(numeroActual);
            }
        }
        return numerosPrimos;
    }

    private boolean esPrimo(int numero) {
        if (numero < 2) {
            return false;
        }
        int raizCuadrada = (int) Math.sqrt(numero);
        for (int divisor = 2; divisor <= raizCuadrada; divisor++) {
            if (numero % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Criba de Eratóstenes: algoritmo optimizado que marca los múltiplos de
     * cada primo encontrado. Complejidad aproximada: O(n * log(log(n))).
     */
    public List<Integer> cribaDeEratostenes(int limite) {
        boolean[] esCompuesto = new boolean[limite + 1];
        List<Integer> numerosPrimos = new ArrayList<>();

        for (int numeroActual = 2; numeroActual <= limite; numeroActual++) {
            if (!esCompuesto[numeroActual]) {
                numerosPrimos.add(numeroActual);
                for (long multiplo = (long) numeroActual * numeroActual;
                     multiplo <= limite;
                     multiplo += numeroActual) {
                    esCompuesto[(int) multiplo] = true;
                }
            }
        }
        return numerosPrimos;
    }
}
