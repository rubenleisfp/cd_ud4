package com.tiendaverde.practicas;

public class Ticket {
    private static final String SEPARADOR = "====================";

    public static void main(String[] args) {
        imprimirCabecera();
        double[] precios = {1.50, 2.00, 3.25};
        double suma = calcularSuma(precios);
        imprimirTotal(suma);
    }

    private static void imprimirSeparador() {
        System.out.println(SEPARADOR);
    }

    private static void imprimirCabecera() {
        imprimirSeparador();
        System.out.println("TiendaVerde");
        imprimirSeparador();
    }

    private static double calcularSuma(double[] precios) {
        double suma = 0;
        for (int i = 0; i < precios.length; i++) {
            suma = suma + precios[i];
        }
        return suma;
    }

    private static void imprimirTotal(double total) {
        imprimirSeparador();
        System.out.printf("Total: %.2f%n", total);
        imprimirSeparador();
    }
}