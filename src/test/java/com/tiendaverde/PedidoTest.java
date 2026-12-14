package com.tiendaverde;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoTest {

    @Test
    void socioConPedidoPequenoTieneDescuentoYEnvio() {
        double[] precios = {3.50, 12.00};
        int[] cantidades = {2, 1};
        Pedido pedido = new Pedido("Ana", precios, cantidades, true);

        assertEquals(26.6805, pedido.calcularTotal(), 0.001);
    }

    @Test
    void noSocioConPedidoPequenoPagaEnvioSinDescuento() {
        double[] precios = {3.50, 12.00};
        int[] cantidades = {2, 1};
        Pedido pedido = new Pedido("Luis", precios, cantidades, false);

        assertEquals(28.9795, pedido.calcularTotal(), 0.001);
    }

    @Test
    void socioConPedidoGrandeTieneDescuentoYNoPagaEnvio() {
        double[] precios = {3.50, 12.00};
        int[] cantidades = {10, 4};
        Pedido pedido = new Pedido("Ana", precios, cantidades, true);

        assertEquals(90.387, pedido.calcularTotal(), 0.001);
    }

    @Test
    void noSocioConCincuentaEurosNoPagaEnvio() {
        double[] precios = {50.0};
        int[] cantidades = {1};
        Pedido pedido = new Pedido("Luis", precios, cantidades, false);

        assertEquals(60.5, pedido.calcularTotal(), 0.001);
    }

    @Test
    void noSocioConMenosDeCincuentaEurosPagaEnvio() {
        double[] precios = {49.99};
        int[] cantidades = {1};
        Pedido pedido = new Pedido("Luis", precios, cantidades, false);

        assertEquals(66.4774, pedido.calcularTotal(), 0.001);
    }

    @Test
    void socioCuyoDescuentoLoBajaDeCincuentaPagaEnvio() {
        double[] precios = {55.0};
        int[] cantidades = {1};
        Pedido pedido = new Pedido("Ana", precios, cantidades, true);

        assertEquals(65.8845, pedido.calcularTotal(), 0.001);
    }

    @Test
    void pedidoVacioCobraEnvioConIva() {
        double[] precios = {};
        int[] cantidades = {};
        Pedido pedido = new Pedido("Luis", precios, cantidades, false);

        assertEquals(5.9895, pedido.calcularTotal(), 0.001);
    }
}