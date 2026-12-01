import java.util.Locale;

// INTERFAZ: obliga a las clases que la usan a tener el metodo mostrar()
interface Mostrar {
    String mostrar();
}

// CLASE ABSTRACTA: es el "padre" de Ferrari, Lamborgini y Porsche.
// No se puede hacer new Auto(), solo new Ferrari(), etc.
public abstract class Auto implements Mostrar {

    char codigo;             // F, L o P
    protected String marca;  // protected: la ven las clases hijas
    protected double precio;

    static int totalAutos = 0;   // static: un solo contador para todos los autos

    // Constructor: se ejecuta al crear el auto
    Auto(char cod, String nombre, double pre) {
        codigo = cod;
        marca = nombre;
        precio = pre;
        totalAutos++;
    }

    // SOBRECARGA: mismo nombre, distintos parametros
    double calcularMonto(int cant) {
        return cant * precio;
    }

    double calcularMonto(int cant, double descuento) {
        return cant * precio * (1 - descuento / 100);
    }

    // Metodo abstracto: sin codigo, cada hijo lo escribe
    abstract String descripcion();

    // Metodo de la interfaz
    public String mostrar() {
        return marca + " - Precio: $" + String.format(Locale.US, "%,.0f", precio);
    }
}