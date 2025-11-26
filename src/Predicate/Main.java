package Predicate;

import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Auto auto1 = new Auto("Toyota", 2018);
        Auto auto2 = new Auto("Chevrolet", 2023);

        // Crear un Predicate que verifique si el auto es reciente (año >= 2020)
        Predicate<Auto> esReciente = a -> a.getAnio() >= 2020;

        // Usar el método test() para evaluar
        System.out.println(auto1.getMarca() + " es reciente? " + esReciente.test(auto1));
        System.out.println(auto2.getMarca() + " es reciente? " + esReciente.test(auto2));

        // Otro Predicate: verificar si la marca empieza con 'T'
        Predicate<Auto> empiezaConT = a -> a.getMarca().startsWith("T");

        System.out.println(auto1.getMarca() + " empieza con T? " + empiezaConT.test(auto1));
        System.out.println(auto2.getMarca() + " empieza con T? " + empiezaConT.test(auto2));
    }
}
