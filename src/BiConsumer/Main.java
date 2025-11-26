package BiConsumer;

import java.util.function.BiConsumer;

public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Mariana", 500000);

        // BiConsumer que deposita dinero en la cuenta
        BiConsumer<CuentaBancaria, Double> depositar = (c, monto) -> {
            c.setSaldo(c.getSaldo() + monto);
            System.out.println("Se depositaron $" + monto + " en la cuenta de " + c.getTitular());
            System.out.println("Nuevo saldo: $" + c.getSaldo());
        };

        // Ejecutar la acción
        depositar.accept(cuenta, 250000.0);
    }
}

