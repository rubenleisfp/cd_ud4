package com.tiendaverde.practicas;

public class Envio {

    private static final double LIMITE_LIGERO = 5;
    private static final double LIMITE_MEDIO = 20;
    private static final double COSTE_LIGERO = 3.5;
    private static final double COSTE_MEDIO = 6.0;
    private static final double COSTE_PESADO = 10.0;
    private static final double SUPLEMENTO_URGENTE = 4.0;

    public static double calcularCoste(double kilos, boolean esUrgente) {
        double coste = calcularCostePorPeso(kilos);
        if (esUrgente) {
            coste = coste + SUPLEMENTO_URGENTE;
        }
        return coste;
    }

    private static double calcularCostePorPeso(double kilos) {
        if (kilos < LIMITE_LIGERO) {
            return COSTE_LIGERO;
        }
        if (kilos < LIMITE_MEDIO) {
            return COSTE_MEDIO;
        }
        return COSTE_PESADO;
    }
}