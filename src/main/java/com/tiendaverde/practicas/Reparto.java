package com.tiendaverde.practicas;

public class Reparto {
    private static final double COSTE_BASE = 3.0;
    private static final double KM_INCLUIDOS = 5;
    private static final double COSTE_KM_EXTRA = 0.5;

    static void imprimirReparto(String nombre, Direccion direccion, double kilometros) {
        double coste = calcularCosteReparto(kilometros);
        System.out.println(nombre);
        System.out.println(direccion.formatear());
        System.out.printf("Reparto: %.2f%n", coste);
    }

    private static double calcularCosteReparto(double kilometros) {
        if (kilometros <= KM_INCLUIDOS) {
            return COSTE_BASE;
        }
        return COSTE_BASE + (kilometros - KM_INCLUIDOS) * COSTE_KM_EXTRA;
    }

    public static void main(String[] args) {
        Direccion direccionAna = new Direccion("Calle Mayor 3", "Lugo", "27001");
        Direccion direccionLuis = new Direccion("Calle Real 8", "Ourense", "32001");
        imprimirReparto("Ana", direccionAna, 3.0);
        imprimirReparto("Luis", direccionLuis, 12.0);
    }
}