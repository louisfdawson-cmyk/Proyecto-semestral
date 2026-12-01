import java.awt.Font;
import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

// Clase principal: menu, lectura de datos y ventanas JOptionPane
public class Main {

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        Ventas ventas = new Ventas();
        int opcion;

        do {
            System.out.println("\n===== SPORT AUTOS =====");
            System.out.println("1. Registrar venta");
            System.out.println("2. Eliminar ultima venta");
            System.out.println("3. Ver informe anual");
            System.out.println("4. Ver ventas registradas");
            System.out.println("5. Ver historial");
            System.out.println("6. Ver catalogo de autos");
            System.out.println("0. Salir");
            opcion = leerNumero("Opcion: ", 0, 6);

            switch (opcion) {
                case 1:
                    pedirVenta(ventas);
                    break;
                case 2:
                    if (ventas.eliminarUltima()) {
                        System.out.println("Ultima venta eliminada.");
                    } else {
                        System.out.println("No hay ventas para eliminar.");
                    }
                    break;
                case 3:
                    ventanaTabla(ventas.informe(), "Informe anual");   // JOptionPane
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, ventas.ventasRegistradas(), "Ventas", JOptionPane.INFORMATION_MESSAGE);
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, ventas.historialTexto(), "Historial", JOptionPane.INFORMATION_MESSAGE);
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null, ventas.catalogo(), "Catalogo de autos", JOptionPane.INFORMATION_MESSAGE);
                    break;
            }
        } while (opcion != 0);

        System.out.println("Fin del programa.");
    }

    // Muestra un texto en una ventana. Usa letra "Monospaced" para que las columnas queden alineadas.
    static void ventanaTabla(String texto, String titulo) {
        JTextArea area = new JTextArea(texto);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setEditable(false);
        JOptionPane.showMessageDialog(null, area, titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    // Pide pais, auto y cantidad
    static void pedirVenta(Ventas ventas) {
        System.out.println("\n1. Estados Unidos  2. Francia  3. Italia");
        int pais = leerNumero("Codigo de pais (1-3): ", 1, 3);

        char auto;
        do 
        {
            System.out.print("Codigo de auto (F, L, P): ");
            String texto = teclado.nextLine().trim().toUpperCase();
            auto = texto.isEmpty() ? ' ' : texto.charAt(0);
        } 
        while (ventas.buscarAuto(auto) == -1);

        int cant = leerNumero("Cantidad vendida: ", 1, 100000);

        ventas.registrar(pais, auto, cant);
        System.out.println("Venta registrada.");
    }

    // Lee un numero y repite la pregunta si no es numero o esta fuera de rango
    static int leerNumero(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            try {
                int num = Integer.parseInt(teclado.nextLine().trim());
                if (num >= min && num <= max) {
                    return num;
                }
            } catch (NumberFormatException e) {
                // no era numero, se vuelve a preguntar
            }
            System.out.println("Dato invalido. Debe ser entre " + min + " y " + max + ".");
        }
    }
}