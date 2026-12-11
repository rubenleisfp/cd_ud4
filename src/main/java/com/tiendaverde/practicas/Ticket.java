package com.tiendaverde.practicas;

public class Ticket {
    public static void main(String[] args) {
        System.out.println("====================");
        System.out.println("TiendaVerde");
        System.out.println("====================");
        double[] precios = {1.50, 2.00, 3.25};
        double suma = 0;
        for (int i = 0; i < precios.length; i++) {
            suma = suma + precios[i];
        }
        System.out.println("====================");
        System.out.printf("Total: %.2f%n", suma);
        System.out.println("====================");
    }
}
