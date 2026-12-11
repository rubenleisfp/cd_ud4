package com.tiendaverde.practicas;

public class Puntos {
    private static final double COMPRA_GRANDE = 100;

    public static int calcular(double compra, boolean esSocio) {
        boolean esCompraGrande = compra >= COMPRA_GRANDE;
        if (esSocio && esCompraGrande) {
            return 20;
        }
        if (esSocio) {
            return 10;
        }
        if (esCompraGrande) {
            return 5;
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println(calcular(150, true));
        System.out.println(calcular(50, true));
        System.out.println(calcular(100, false));
        System.out.println(calcular(99, false));
    }
}