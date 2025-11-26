package Consumer;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        // Crear un objeto Producto
        Producto p1 = new Producto("Teclado mecánico", 150_000);

        // Crear un Consumer que aplique una acción: mostrar su información
        Consumer<Producto> mostrarProducto = prod ->
                System.out.println("Producto: " + prod.getNombre() + " | Precio: $" + prod.getPrecio());

        // Ejecutar la acción
        mostrarProducto.accept(p1);

        // Otro Consumer: aplicar descuento del 10%
        Consumer<Producto> aplicarDescuento = prod -> {
            double nuevoPrecio = prod.getPrecio() * 0.9;
            System.out.println("Precio con descuento: $" + nuevoPrecio);
        };

        // Ejecutar el segundo Consumer
        aplicarDescuento.accept(p1);
    }
}

