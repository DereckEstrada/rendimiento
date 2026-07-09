import javax.swing.SwingUtilities;

/**
 * Punto de entrada de la aplicación de escritorio.
 * Ejecutar localmente (con entorno gráfico) para hacer las pruebas de
 * rendimiento con VisualVM conectado a este proceso.
 */
public class Main {
    public static void main(String[] argumentos) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
            ventanaPrincipal.setVisible(true);
        });
    }
}
