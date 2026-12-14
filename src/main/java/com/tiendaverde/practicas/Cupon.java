package com.tiendaverde.practicas;

public class Cupon {

    private static final String TIPO_PORCENTAJE = "PORCENTAJE";
    private static final String TIPO_FIJO = "FIJO";
    private static final double DESCUENTO_PORCENTAJE = 0.15;
    private static final double DESCUENTO_FIJO = 5;

    public static double aplicar(double importe, String tipo) {
        if (tipo.equals(TIPO_PORCENTAJE)) {
            return importe - importe * DESCUENTO_PORCENTAJE;
        }
        if (tipo.equals(TIPO_FIJO)) {
            return Math.max(importe - DESCUENTO_FIJO, 0);
        }
        return importe;
    }
}