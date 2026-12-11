package com.tiendaverde;

public class Pedido {

    private static final double DESCUENTO_SOCIO = 0.10;
    private static final double COSTE_ENVIO = 4.95;
    private static final double IVA = 0.21;
    private static final double ENVIO_GRATIS_DESDE = 50.0;

    private String nombreCliente;
    private double[] precios;
    private int[] cantidades;
    private boolean esSocio;

    public Pedido(String nombreCliente, double[] precios,
                  int[] cantidades, boolean esSocio) {
        this.nombreCliente = nombreCliente;
        this.precios = precios;
        this.cantidades = cantidades;
        this.esSocio = esSocio;
    }

    private double calcularSubtotal() {
        double subtotal = 0;

        for (int i = 0; i < precios.length; i++) {
            subtotal += precios[i] * cantidades[i];
        }

        return subtotal;
    }

    private double calcularDescuento(double importe) {
        if (esSocio) {
            return importe * DESCUENTO_SOCIO;
        }

        return 0;
    }

    private double calcularGastosEnvio(double importe) {
        if (importe < ENVIO_GRATIS_DESDE) {
            return COSTE_ENVIO;
        }

        return 0;
    }

    private double calcularIVA(double baseImponible) {
        return baseImponible * IVA;
    }

    public double calcularTotal() {
        double subtotal = calcularSubtotal();

        double descuento = calcularDescuento(subtotal);

        double importeConDescuento = subtotal - descuento;

        double envio = calcularGastosEnvio(importeConDescuento);

        double baseImponible = importeConDescuento + envio;

        double iva = calcularIVA(baseImponible);

        return baseImponible + iva;
    }

    public void imprimirPedido() {
        System.out.println("Pedido de " + nombreCliente);
        System.out.printf("Subtotal: %.2f euros%n", calcularSubtotal());
        System.out.printf("Total: %.2f euros%n", calcularTotal());
    }
}