package modelos;

import java.util.Scanner;

public class MenuPrincipal {

    private Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== CONVERSOR DE MONEDAS ===");
            System.out.println("1. USD a PEN");
            System.out.println("2. PEN a USD");
            System.out.println("3. USD a ARS");
            System.out.println("4. ARS a USD");
            System.out.println("5. USD a BRL");
            System.out.println("6. BRL a USD");
            System.out.println("7. Ver lista de más monedas");
            System.out.println("8. Salir");
            System.out.println("============================");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                continuar = verificarNumero(opcion);
            } catch (java.util.InputMismatchException e) {
                System.err.println("Solo se permiten números");
                // Consume el token inválido SOLO si hay línea disponible
                if (scanner.hasNextLine()) {
                    scanner.nextLine();
                }
            } catch (java.util.NoSuchElementException e) {
                // Scanner cerrado o sin más input
                System.err.println("\nEntrada cerrada. Finalizando programa.");
                continuar = false;
            } catch (Exception e) {
                System.err.println("Error inesperado: " + e.getMessage());
                continuar = false;
            }
        }

        scanner.close();
        System.out.println("¡Gracias por usar el conversor!");
    }

    private boolean verificarNumero(int opcion) {
        switch (opcion) {
            case 1 -> {
                double monto = leerMontoSeguro();
                MenuConversor conversor = new MenuConversor("USD", "PEN", monto);
                conversor.realizarConversion();
                return true;
            }

            case 2 -> {
                double monto = leerMontoSeguro();
                MenuConversor conversor = new MenuConversor("PEN", "USD", monto);
                conversor.realizarConversion();
                return true;
            }

            case 3 -> {
                double monto = leerMontoSeguro();
                MenuConversor conversor = new MenuConversor("USD", "ARS", monto);
                conversor.realizarConversion();
                return true;
            }

            case 4 -> {
                double monto = leerMontoSeguro();
                MenuConversor conversor = new MenuConversor("ARS", "USD", monto);
                conversor.realizarConversion();
                return true;
            }

            case 5 -> {
                double monto = leerMontoSeguro();
                MenuConversor conversor = new MenuConversor("USD", "BRL", monto);
                conversor.realizarConversion();
                return true;
            }

            case 6 -> {
                double monto = leerMontoSeguro();
                MenuConversor conversor = new MenuConversor("BRL", "USD", monto);
                conversor.realizarConversion();
                return true;
            }

            case 7 -> {
                MenuSecundario convertir = new MenuSecundario(scanner);
                convertir.listarMenu();
                return true;
            }

            case 8 -> {
                System.out.println("Saliendo...");
                return false;
            }

            default -> {
                System.err.println("ERROR: Marca un número entre 1 y 8.");
                return true;
            }
        }
    }

    private double leerMontoSeguro() {
        while (true) {
            System.out.println("Ingresa el monto a convertir");
            try {
                String input = scanner.nextLine();

                if (input.trim().isEmpty()) {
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
