package com.cine;

import java.io.FileReader;
import java.io.IOException;
import java.io.UncheckedIOException;

public class Taquilla {

    public double calcularPrecio(String tipo, int edad) {
        double precio = 8.0;
        if ("ESTUDIANTE".equals(tipo)) {
            precio = 6.0;
        }
        if (edad < 12) {
            precio = precio * 0.5;
        }
        return precio;
    }

    public String leerSala(String ruta) {
        try (FileReader lector = new FileReader(ruta)) {
            return String.valueOf(lector.read());
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo leer la sala", e);
        }
    }

    public int longitudNombreSala(String nombre) {
        return nombre == null ? 0 : nombre.length();
    }
}