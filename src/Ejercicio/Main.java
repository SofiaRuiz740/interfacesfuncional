package Ejercicio;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Lista de personas
        List<Persona> personas = Arrays.asList(
                new Persona("Juan", 22, "Bogotá"),
                new Persona("María", 17, "Cali"),
                new Persona("Pedro", 30, "Medellín"),
                new Persona("Laura", 25, "Bogotá"),
                new Persona("Andrés", 19, "Barranquilla")
        ); 

        System.out.println("=== Nombres de todas las personas ===");
        personas.forEach(p -> System.out.println(p.getNombre()));

        System.out.println("\n=== Mayores de edad ===");
        personas.stream()
                .filter(p -> p.getEdad() >= 18)
                .forEach(p -> System.out.println(p));

        System.out.println("\n=== Lista de nombres ===");
        List<String> nombres = personas.stream()
                .map(Persona::getNombre)
                .toList();
        nombres.forEach(System.out::println);

        System.out.println("\n=== Nombre y ciudad ===");
        personas.forEach(p -> System.out.println(p.getNombre() + " vive en " + p.getCiudad()));

        System.out.println("\n=== Mensaje personalizado ===");
        personas.forEach(p -> System.out.println("Hola " + p.getNombre() + ", tienes " + p.getEdad() + " años."));

        System.out.println("\n=== Generar persona aleatoria ===");
        Persona aleatoria = generarPersonaAleatoria();
        System.out.println(aleatoria);

        System.out.println("\n=== Nombres en mayúsculas ===");
        personas.stream()
                .map(p -> p.getNombre().toUpperCase())
                .forEach(System.out::println);

        System.out.println("\n=== Personas que viven en Bogotá ===");
        personas.stream()
                .filter(p -> p.getCiudad().equalsIgnoreCase("Bogotá"))
                .forEach(System.out::println);

        System.out.println("\n=== Lista de mensajes ===");
        List<String> mensajes = personas.stream()
                .map(p -> p.getNombre() + " (" + p.getEdad() + " años) es de " + p.getCiudad())
                .toList();
        mensajes.forEach(System.out::println);
    }

    // Función para generar una persona aleatoria
    public static Persona generarPersonaAleatoria() {
        List<String> nombres = Arrays.asList("Carlos", "Ana", "Luis", "Diana", "Sofía");
        List<String> ciudades = Arrays.asList("Bogotá", "Medellín", "Cali", "Barranquilla", "Cartagena");
        Random r = new Random();
        String nombre = nombres.get(r.nextInt(nombres.size()));
        int edad = r.nextInt(60) + 1;
        String ciudad = ciudades.get(r.nextInt(ciudades.size()));
        return new Persona(nombre, edad, ciudad);
    }
}