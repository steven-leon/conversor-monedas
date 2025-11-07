package modelos;

import servicios.ConversorMoneda;

public class MenuConversor {
    private String origen;
    private String destino;
    private double monto;

    public MenuConversor(String origen, String destino, double monto) {
        this.origen = origen;
        this.destino = destino;
        this.monto = monto;
    }

    public void realizarConversion() {

        ConversorMoneda conversor = new ConversorMoneda();
        double tasa = conversor.hacerConversion(origen, destino);

        if (tasa < 0) {
            System.out.println("Error al obtener la tasa de cambio. Intente de nuevo.");
        } else {
            double resultado = monto * tasa;
            System.out.println(monto + " " + origen + " = " + resultado + " " + destino);
        }
    }
}
