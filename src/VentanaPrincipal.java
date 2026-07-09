import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Interfaz gráfica (Java Swing) del "Analizador de Números Primos".
 *
 * Permite al usuario ingresar un límite N y comparar el tiempo de ejecución
 * de dos algoritmos (método ingenuo vs. criba de Eratóstenes). Esta ventana
 * es intencionalmente sencilla: el objetivo académico es servir como sujeto
 * de prueba para una herramienta de testing de rendimiento (VisualVM), no
 * demostrar un diseño de interfaz complejo.
 */
public class VentanaPrincipal extends JFrame {

    private final JTextField campoLimite;
    private final JButton botonMetodoIngenuo;
    private final JButton botonCribaEratostenes;
    private final JTextArea areaResultados;
    private final JLabel etiquetaEstado;
    private final CalculadoraPrimos calculadoraPrimos;

    public VentanaPrincipal() {
        super("Analizador de Números Primos - Prueba de Rendimiento");
        calculadoraPrimos = new CalculadoraPrimos();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.add(new JLabel("Límite superior (N):"));
        campoLimite = new JTextField("2000000", 12);
        panelSuperior.add(campoLimite);

        botonMetodoIngenuo = new JButton("Ejecutar método ingenuo");
        botonCribaEratostenes = new JButton("Ejecutar criba de Eratóstenes");
        panelSuperior.add(botonMetodoIngenuo);
        panelSuperior.add(botonCribaEratostenes);

        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollResultados = new JScrollPane(areaResultados);

        etiquetaEstado = new JLabel("Listo. Ingrese un límite y elija un algoritmo.");
        etiquetaEstado.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        add(panelSuperior, BorderLayout.NORTH);
        add(scrollResultados, BorderLayout.CENTER);
        add(etiquetaEstado, BorderLayout.SOUTH);

        botonMetodoIngenuo.addActionListener(evento -> ejecutarPrueba(false));
        botonCribaEratostenes.addActionListener(evento -> ejecutarPrueba(true));
    }

    /**
     * Ejecuta el algoritmo seleccionado en un hilo en segundo plano
     * (SwingWorker) para no bloquear la interfaz mientras se mide el
     * rendimiento, y muestra tiempo de ejecución, memoria aproximada
     * utilizada y cantidad de primos encontrados.
     */
    private void ejecutarPrueba(boolean usarCriba) {
        int limite;
        try {
            limite = Integer.parseInt(campoLimite.getText().trim());
        } catch (NumberFormatException excepcion) {
            JOptionPane.showMessageDialog(this, "Ingrese un número entero válido.",
                    "Entrada inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }

        botonMetodoIngenuo.setEnabled(false);
        botonCribaEratostenes.setEnabled(false);
        etiquetaEstado.setText("Ejecutando " + (usarCriba ? "criba de Eratóstenes" : "método ingenuo") + "...");

        SwingWorker<String, Void> tareaSegundoPlano = new SwingWorker<>() {
            @Override
            protected String doInBackground() {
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
                double memoriaUsadaMB = (memoriaDespues - memoriaAntes) / (1024.0 * 1024.0);

                return String.format(
                        "Algoritmo: %s%nLímite (N): %,d%nPrimos encontrados: %,d%nTiempo de ejecución: %.3f ms%nMemoria aproximada usada: %.2f MB%n%n",
                        usarCriba ? "Criba de Eratóstenes" : "Método ingenuo",
                        limite, primosEncontrados.size(), milisegundos, memoriaUsadaMB);
            }

            @Override
            protected void done() {
                try {
                    areaResultados.append(get());
                } catch (Exception excepcion) {
                    areaResultados.append("Ocurrió un error durante la ejecución: " + excepcion.getMessage() + "\n");
                } finally {
                    botonMetodoIngenuo.setEnabled(true);
                    botonCribaEratostenes.setEnabled(true);
                    etiquetaEstado.setText("Listo. Ingrese un límite y elija un algoritmo.");
                }
            }
        };
        tareaSegundoPlano.execute();
    }
}
