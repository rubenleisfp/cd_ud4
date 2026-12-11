package com.tiendaverde.practicas;

public class Caja {
    private static final double TIPO_IVA = 0.21;

    public static void main(String[] args) {
        double precioUnitario = 2.5;
        int unidades = 12;
        double base = precioUnitario * unidades;
        double iva = base * TIPO_IVA;
        System.out.printf("Base: %.2f%n", base);
        System.out.printf("IVA: %.2f%n", iva);
        System.out.printf("Total: %.2f%n", base + iva);
    }
}