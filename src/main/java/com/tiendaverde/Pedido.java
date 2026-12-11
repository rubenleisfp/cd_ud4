package com.tiendaverde;


public class Pedido {
    private String n;
    private double[] p;
    private int[] c;
    private boolean s;


    public Pedido(String n, double[] p, int[] c, boolean s) {
        this.n = n;
        this.p = p;
        this.c = c;
        this.s = s;
    }


    public double calc() {
        double x = 0;
        for (int i = 0; i < p.length; i++) {
            x = x + p[i] * c[i];
        }
        if (s == true) {
            x = x - x * 0.10;
        }
        if (x < 50) {
            x = x + 4.95;
        }
        return x * 1.21;
    }


    public void imp() {
        double x = 0;
        for (int i = 0; i < p.length; i++) {
            x = x + p[i] * c[i];
        }
        if (s == true) {
            x = x - x * 0.10;
        }
        if (x < 50) {
            x = x + 4.95;
        }
        System.out.println("Pedido de " + n);
        System.out.printf("Total: %.2f euros%n", x * 1.21);
    }
}
