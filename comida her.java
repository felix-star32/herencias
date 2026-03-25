public class Producto {

    protected String nombre;
    protected double precio;

    // Constructor
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void mostrarProducto() {
        System.out.println(nombre + " - $" + precio);
    }
}

public class Hamburguesa extends Producto {

    private String tipoCarne;

    // Constructor
    public Hamburguesa(String nombre, double precio, String tipoCarne) {
        super(nombre, precio); // Llama al constructor de la clase padre
        this.tipoCarne = tipoCarne;
    }

    // Método sobrescrito
    @Override
    public void mostrarProducto() {
        System.out.println(nombre + " (" + tipoCarne + ") - $" + precio);
    }
}

public class Bebida extends Producto {

    private String tamaño;

    // Constructor
    public Bebida(String nombre, double precio, String tamaño) {
        super(nombre, precio);
        this.tamaño = tamaño;
    }

    // Método sobrescrito
    @Override
    public void mostrarProducto() {
        System.out.println(nombre + " Tamaño: " + tamaño + " - $" + precio);
    }
}

import java.util.ArrayList;

public class Orden {

    private ArrayList<Producto> productos;

    public Orden() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void mostrarOrden() {
        double total = 0;

        System.out.println("---- Orden ----");

        for (Producto p : productos) {
            p.mostrarProducto();
            total += p.getPrecio();
        }

        System.out.println("Total: $" + total);
    }
}

public class Main {
    public static void main(String[] args) {

        // Objetos usando clases derivadas
        Hamburguesa h1 = new Hamburguesa("Hamburguesa Especial", 90.0, "Res");
        Bebida b1 = new Bebida("Refresco", 30.0, "Grande");

        // También se puede usar la clase base
        Producto p1 = new Producto("Papas", 40.0);

        // Crear orden
        Orden orden = new Orden();

        orden.agregarProducto(h1);
        orden.agregarProducto(b1);
        orden.agregarProducto(p1);

        orden.mostrarOrden();
    }
}
