package com.tiendaverde.practicas;

public class Caja {
    public static void main(String[] args) {
        double a = 2.5;
        int b = 12;
        double c = a * b;
        double d = c * 0.21;
        System.out.printf("Base: %.2f%n", c);
        System.out.printf("IVA: %.2f%n", d);
        System.out.printf("Total: %.2f%n", c + d);
    }
}
