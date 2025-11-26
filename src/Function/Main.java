package Function;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Empleado e1 = new Empleado("Ana", 2500000);
        Empleado e2 = new Empleado("Carlos", 4800000);

        // Function que transforma un empleado en un texto descriptivo
        Function<Empleado, String> descripcion = emp ->
                "Empleado: " + emp.getNombre() + " gana $" + emp.getSalario();

        System.out.println(descripcion.apply(e1));
        System.out.println(descripcion.apply(e2));

        // Otra Function que transforma un empleado en su salario aumentado en 10%
        Function<Empleado, Double> salarioAumentado = emp -> emp.getSalario() * 1.10;

        System.out.println("Nuevo salario de " + e1.getNombre() + ": $" + salarioAumentado.apply(e1));
        System.out.println("Nuevo salario de " + e2.getNombre() + ": $" + salarioAumentado.apply(e2));
    }
}

