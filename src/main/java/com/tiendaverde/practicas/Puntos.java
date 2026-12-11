package com.tiendaverde.practicas;

public class Puntos {
    public static int calcular(double compra, boolean esSocio) {
        int r;
        if (esSocio == true) {
            if (compra >= 100) { r = 20; } else { r = 10; }
        } else {
            if (compra >= 100) { r = 5; } else { r = 0; }
        }
        return r;
    }


    public static void main(String[] args) {
        System.out.println(calcular(150, true));
        System.out.println(calcular(50, true));
        System.out.println(calcular(100, false));
        System.out.println(calcular(99, false));
    }
}
