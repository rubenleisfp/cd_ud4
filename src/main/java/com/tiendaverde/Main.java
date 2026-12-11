package com.tiendaverde;


public class Main {
    public static void main(String[] args) {
        // Dos productos: 2 unidades de 3,50 y 1 unidad de 12,00
        double[] precios = {3.50, 12.00};
        int[] cantidades = {2, 1};


        // El último valor indica que el cliente es socio
        Pedido pedido = new Pedido("Ana", precios, cantidades, true);
        pedido.imprimirPedido();
    }
}
