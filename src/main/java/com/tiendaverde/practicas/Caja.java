package com.tiendaverde.practicas;

import java.util.logging.Logger;

public class Caja {
    private static final double TIPO_IVA = 0.21;

    private static final Logger LOGGER =
            Logger.getLogger(Caja.class.getName());


    public static void main(String[] args) {
        double precioUnitario = 2.5;
        int unidades = 12;
        double base = precioUnitario * unidades;
        double iva = base * TIPO_IVA;
        double total = base + iva;

        LOGGER.info(String.format("Base: %.2f", base));
        LOGGER.info(String.format("IVA: %.2f", iva));
        LOGGER.info(String.format("Total: %.2f", total));
    }
}