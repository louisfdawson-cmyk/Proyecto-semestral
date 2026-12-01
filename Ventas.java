import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Locale;

// Guarda los datos de una venta
class Venta {
    int pais;
    char auto;
    int cant;

    Venta(int p, char a, int c) {
        pais = p;
        auto = a;
        cant = c;
    }
}

// Logica del programa: guarda las ventas, calcula y arma el informe
public class Ventas {

    static final int PAISES = 3;   // final = constante, no cambia
    static final int AUTOS = 3;

    // VECTORES
    String[] nombrePais = {"ESTADOS UNIDOS", "FRANCIA", "ITALIA"};
    Auto[] autos = {new Ferrari(), new Lamborgini(), new Porsche()};   // POLIMORFISMO

    // MATRICES (filas = paises, columnas = autos)
    int[][] matCant;
    double[][] matMonto;

    // Vectores de totales
    int[] cantPais, cantAuto;
    double[] montoPais, montoAuto;
    int totalCant;
    double totalMonto;

    // COLECCIONES
    private ArrayList<Venta> lista = new ArrayList<>();
    private LinkedList<String> historial = new LinkedList<>();

    // Busca la posicion del auto por su letra. Devuelve -1 si no existe.
    int buscarAuto(char letra) {
        for (int i = 0; i < AUTOS; i++) {
            if (autos[i].codigo == letra) {
                return i;
            }
        }
        return -1;
    }

    // ---------- REGISTRAR Y ELIMINAR ----------

    void registrar(int pais, char auto, int cant) {
        lista.add(new Venta(pais, auto, cant));
        historial.add("Registrada: pais " + pais + ", auto " + auto + ", cantidad " + cant);
    }

    boolean eliminarUltima() {
        if (lista.isEmpty()) {
            return false;
        }
        Venta v = lista.remove(lista.size() - 1);
        historial.add("Eliminada: pais " + v.pais + ", auto " + v.auto + ", cantidad " + v.cant);
        return true;
    }

    // ---------- CALCULOS ----------

    void calcular() {
        // Se crean vacios (en cero) cada vez
        matCant = new int[PAISES][AUTOS];
        matMonto = new double[PAISES][AUTOS];
        cantPais = new int[PAISES];
        montoPais = new double[PAISES];
        cantAuto = new int[AUTOS];
        montoAuto = new double[AUTOS];
        totalCant = 0;
        totalMonto = 0;

        // Cada venta se suma en su casilla de la matriz
        for (Venta v : lista) {
            int p = v.pais - 1;
            int a = buscarAuto(v.auto);
            matCant[p][a] += v.cant;
            matMonto[p][a] += autos[a].calcularMonto(v.cant);
        }

        // Totales por pais, por auto y generales
        for (int p = 0; p < PAISES; p++) {
            for (int a = 0; a < AUTOS; a++) {
                cantPais[p] += matCant[p][a];
                montoPais[p] += matMonto[p][a];
                cantAuto[a] += matCant[p][a];
                montoAuto[a] += matMonto[p][a];
                totalCant += matCant[p][a];
                totalMonto += matMonto[p][a];
            }
        }
    }

    // Posicion del pais con mas monto
    int paisMayor() {
        int mayor = 0;
        for (int p = 1; p < PAISES; p++) {
            if (montoPais[p] > montoPais[mayor]) {
                mayor = p;
            }
        }
        return mayor;
    }

    // Posicion del auto con mas monto
    int autoMayor() {
        int mayor = 0;
        for (int a = 1; a < AUTOS; a++) {
            if (montoAuto[a] > montoAuto[mayor]) {
                mayor = a;
            }
        }
        return mayor;
    }

    // ---------- TEXTOS PARA JOptionPane ----------

    // Una celda de la tabla: cantidad + monto
    String celda(int cant, double monto) {
        return String.format(Locale.US, "%4d %,11.0f ", cant, monto);
    }

    String informe() {
        calcular();
        String linea = "-".repeat(83) + "\n";

        String t = "                         SPORT AUTOS\n";
        t += "              INFORME ANUAL POR PAIS Y MARCA DE AUTO\n";
        t += linea;

        // Encabezado
        t += String.format("%-15s", "NOMBRE");
        for (Auto a : autos) {
            t += String.format("%-17s", a.marca);
        }
        t += "TOTALES\n";
        t += String.format("%-15s", "PAIS");
        for (int i = 0; i <= AUTOS; i++) {
            t += String.format("%-5s%11s ", "CANT.", "MONTO");
        }
        t += "\n" + linea;

        // Una fila por pais
        for (int p = 0; p < PAISES; p++) {
            t += String.format("%-15s", nombrePais[p]);
            for (int a = 0; a < AUTOS; a++) {
                t += celda(matCant[p][a], matMonto[p][a]);
            }
            t += celda(cantPais[p], montoPais[p]) + "\n";
        }

        // Fila de totales por auto
        t += linea;
        t += String.format("%-15s", "T. AUTO:");
        for (int a = 0; a < AUTOS; a++) {
            t += celda(cantAuto[a], montoAuto[a]);
        }
        t += celda(totalCant, totalMonto) + "\n" + linea;

        // Resultados finales
        int p = paisMayor();
        int a = autoMayor();
        t += String.format(Locale.US, "\nPAIS MAYOR VENDEDOR: %s   CANTIDAD: %d   MONTO: %,.0f",
                nombrePais[p], cantPais[p], montoPais[p]);
        t += String.format(Locale.US, "\nTIPO DE AUTO + VENDIDO: %s   CANTIDAD: %d   MONTO: %,.0f",
                autos[a].marca, cantAuto[a], montoAuto[a]);
        t += "\nCANTIDAD TOTAL DE AUTOS VENDIDOS: " + totalCant;
        t += String.format(Locale.US, "\nMONTO TOTAL DE AUTOS VENDIDOS: %,.0f", totalMonto);
        return t;
    }

    // POLIMORFISMO: cada auto usa su propio mostrar()
    String catalogo() {
        String t = "";
        for (Auto a : autos) {
            t += a.mostrar() + "\n\n";
        }
        return t + "Total de modelos: " + Auto.totalAutos;
    }

    // Recorre el ArrayList con for y get()
    String ventasRegistradas() {
        if (lista.isEmpty()) {
            return "No hay ventas.";
        }
        String t = "";
        for (int i = 0; i < lista.size(); i++) {
            Venta v = lista.get(i);
            t += (i + 1) + ". " + nombrePais[v.pais - 1] + " | Auto: " + v.auto + " | Cantidad: " + v.cant + "\n";
        }
        return t;
    }

    // Recorre la LinkedList con foreach
    String historialTexto() {
        if (historial.isEmpty()) {
            return "Sin movimientos.";
        }
        String t = "";
        for (String linea : historial) {
            t += linea + "\n";
        }
        return t;
    }
}