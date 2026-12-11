package com.tiendaverde.practicas;

public class Reparto {
    static void imp(String n, String c, String ci, String cp, double k) {
        double x;
        if (k <= 5) {
            x = 3.0;
        } else {
            x = 3.0 + (k - 5) * 0.5;
        }
        System.out.println(n);
        System.out.println(c + ", " + cp + " " + ci);
        System.out.printf("Reparto: %.2f%n", x);
    }


    public static void main(String[] args) {
        imp("Ana", "Calle Mayor 3", "Lugo", "27001", 3.0);
        imp("Luis", "Calle Real 8", "Ourense", "32001", 12.0);
    }
}
