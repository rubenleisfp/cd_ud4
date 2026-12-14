package com.tiendaverde.practicas;


import com.tiendaverde.Pedido;

import java.io.FileWriter;
import java.io.IOException;


public class ExportadorPedido {


    public void exportar(Pedido pedido, String ruta, String formato) {
        String contenido = "";
        int intentos = 0;
        if (formato == "TXT") {
            contenido = "Pedido: " + pedido.calcularTotal();
        }
        try {
            FileWriter escritor = new FileWriter(ruta);
            escritor.write(contenido);
        } catch (IOException e) {
        }
        // System.out.println("Exportado");
    }
}
