package Supplier;

import java.util.function.Supplier;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        String[] nombres = {"Manzana", "Banano", "Fresa", "Uva", "Mango"};
        String[] colores = {"Roja", "Amarilla", "Rosada", "Morada", "Naranja"};
        Random rand = new Random();

        // Supplier que genera una fruta aleatoria
        Supplier<Fruta> generarFruta = () -> {
            int i = rand.nextInt(nombres.length);
            return new Fruta(nombres[i], colores[i]);
        };

        // Proveer varias frutas
        System.out.println("Fruta 1: " + generarFruta.get());
        System.out.println("Fruta 2: " + generarFruta.get());
        System.out.println("Fruta 3: " + generarFruta.get());
    }
}

