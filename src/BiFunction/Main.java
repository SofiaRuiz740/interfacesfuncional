package BiFunction;

import java.util.function.BiFunction;

public class Main {
    public static void main(String[] args) {
        // BiFunction que combina base y altura para crear un rectángulo
        BiFunction<Double, Double, Rectangulo> crearRectangulo = (b, h) -> new Rectangulo(b, h);

        // Ejecutar la función
        Rectangulo r1 = crearRectangulo.apply(5.0, 3.5);
        Rectangulo r2 = crearRectangulo.apply(8.0, 2.0);

        System.out.println(r1);
        System.out.println(r2);

        // Otra BiFunction: combinar dos números para calcular el promedio
        BiFunction<Integer, Integer, Double> promedio = (x, y) -> (x + y) / 2.0;
        System.out.println("Promedio de 8 y 10 = " + promedio.apply(8, 10));
    }
}

