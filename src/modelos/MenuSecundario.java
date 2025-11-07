package modelos;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class MenuSecundario {

    private final Scanner scanner;

    private static final List<String> MONEDAS_VALIDAS = Arrays.asList(
            "PEN", "USD", "EUR", "GBP", "ARS",
            "BRL", "MXN", "JPY", "CLP", "COP"
    );

    public MenuSecundario(Scanner scanner) {
        this.scanner = scanner;
    }

    public void listarMenu() {
        System.out.println(
                "\n=== CÓDIGOS DE MONEDA PARA EL CONVERSOR ===\n" +
                        "1. Perú: Sol peruano (PEN)\n" +
                        "2. Estados Unidos: Dólar estadounidense (USD)\n" +
                        "3. Eurozona: Euro (EUR)\n" +
                        "4. Reino Unido: Libra esterlina (GBP)\n" +
                        "5. Argentina: Peso argentino (ARS)\n" +
                        "6. Brasil: Real brasileño (BRL)\n" +
                        "7. México: Peso mexicano (MXN)\n" +
                        "8. Japón: Yen japonés (JPY)\n" +
                        "9. Chile: Peso chileno (CLP)\n" +
                        "10. Colombia: Peso colombiano (COP)\n" +
                        "=========================================");
        insertarMonedas();
    }

    private void insertarMonedas() {
        // ✅ Mostrar el prompt ANTES de llamar a leerCodigo
        String monedaOrigen = leerCodigo("Ingresa el CÓDIGO de la moneda que deseas convertir (Ej: PEN, ARS)");

        if (monedaOrigen == null) {
            // Usuario canceló
            return;
        }

        String monedaDestino = leerCodigo("Ingresa el CÓDIGO de la moneda de destino (Ej: USD, EUR)");

        if (monedaDestino == null) {
            // Usuario canceló
            return;
        }

        if (!verificarMonedas(monedaOrigen, monedaDestino)) {
            System.err.println("Error: Códigos inválidos o iguales. Regresando al menú principal.");
            return;
        }

        double monto = leerMontoSeguro();
        MenuConversor conversor = new MenuConversor(monedaOrigen, monedaDestino, monto);
        conversor.realizarConversion();
    }

    // ✅ Recibe el mensaje como parámetro y lo muestra dentro del bucle
    private String leerCodigo(String mensaje) {
        int intentos = 0;
        int maxIntentos = 3;

        while (intentos < maxIntentos) {
            System.out.println(mensaje); // Mostrar el mensaje en cada iteración

            if (!scanner.hasNextLine()) {
                return null; // Scanner cerrado
            }

            String codigo = scanner.nextLine().trim().toUpperCase();

            if (codigo.isEmpty()) {
                System.err.println("Error: El código no puede estar vacío.");
                intentos++;
                continue;
            }

            return codigo;
        }

        System.err.println("Demasiados intentos fallidos. Regresando al menú principal.");
        return null;
    }

    private boolean verificarMonedas(String origen, String destino) {
        if (origen.equals(destino)) {
            System.err.println("Error: La moneda de origen y destino no pueden ser iguales.");
            return false;
        }

        boolean origenValido = MONEDAS_VALIDAS.contains(origen);
        boolean destinoValido = MONEDAS_VALIDAS.contains(destino);

        if (!origenValido || !destinoValido) {
            System.err.println("Error: Una o ambas monedas no están en la lista de códigos válidos.");
            return false;
        }

        return true;
    }

    private double leerMontoSeguro() {
        while (true) {
            System.out.println("Ingresa el monto a convertir");
            try {
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    System.err.println("Error: La entrada no puede estar vacía.");
                    continue;
                }

                double monto = Double.parseDouble(input);

                if (monto <= 0) {
                    System.err.println("Error: El monto debe ser mayor a 0.");
                    continue;
                }

                return monto;

            } catch (NumberFormatException e) {
                System.err.println("Error: Ingresa solo números decimales o enteros (Ej: 150.50).");
            }
        }
    }
}
