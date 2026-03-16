import java.util.ArrayList;
import java.time.LocalDate;

public class SistemaSupermercado {

    static class Compra {

        String nombreCliente;
        String cedula;
        String producto;
        String categoria;
        String caducidad;
        int cantidad;
        double precio;
        double total;
        LocalDate fechaCompra;

        public Compra(String nombreCliente, String cedula, String producto,
                      String categoria, String caducidad, int cantidad, double precio) {

            this.nombreCliente = nombreCliente;
              this.fechaCompra = LocalDate.now();
            this.cedula = cedula;
            this.producto = producto;
            this.categoria = categoria;
            this.caducidad = caducidad;
            this.cantidad = cantidad;
            this.precio = precio;
            this.total = cantidad * precio;

        }

        public void mostrar() {

            System.out.println("Cliente: " + nombreCliente);
            System.out.println("Cédula: " + cedula);
            System.out.println("Producto: " + producto);
            System.out.println("Categoría: " + categoria);
            System.out.println("Caducidad: " + caducidad);
            System.out.println("Fecha de compra: " + fechaCompra);
            System.out.println("Cantidad: " + cantidad);
            System.out.println("Precio: $" + precio);
            System.out.println("Total compra: $" + total);
            System.out.println("------------------------------");
        }
    }

    public static void main(String[] args) {

        ArrayList<Compra> listaCompras = new ArrayList<>();

        // Datos automáticos
        listaCompras.add(new Compra("Juan Pérez", "001-1234567-8",
                "Leche", "Lácteos", "10/06/2026", 2, 80));

        listaCompras.add(new Compra("Ana López", "002-9876543-1",
                "Pan", "Panadería", "05/04/2026", 3, 40));

        listaCompras.add(new Compra("Carlos Díaz", "003-5555555-5",
                "Arroz", "Granos", "20/12/2026", 1, 120));

        double totalVentas = 0;

        System.out.println("===== COMPRAS DEL SUPERMERCADO =====\n");

        for (Compra c : listaCompras) {
            c.mostrar();
            totalVentas += c.total;
        }

        System.out.println("TOTAL DE VENTAS: $" + totalVentas);
    }
}