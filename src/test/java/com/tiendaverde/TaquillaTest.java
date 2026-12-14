package com.tiendaverde;

import com.cine.Taquilla;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TaquillaTest {

    // --- Pruebas con literales: pasan también con el código original ---

    @Test
    void adultoGeneralPagaElPrecioBase() {
        Taquilla taquilla = new Taquilla();

        assertEquals(8.0, taquilla.calcularPrecio("GENERAL", 30), 0.001);
    }

    @Test
    void estudianteAdultoPagaTarifaReducida() {
        Taquilla taquilla = new Taquilla();

        assertEquals(6.0, taquilla.calcularPrecio("ESTUDIANTE", 30), 0.001);
    }

    @Test
    void ninoGeneralPagaLaMitad() {
        Taquilla taquilla = new Taquilla();

        assertEquals(4.0, taquilla.calcularPrecio("GENERAL", 11), 0.001);
    }

    @Test
    void conDoceAnosYaSePagaElPrecioCompleto() {
        Taquilla taquilla = new Taquilla();

        assertEquals(8.0, taquilla.calcularPrecio("GENERAL", 12), 0.001);
    }

    @Test
    void ninoEstudiantePagaLaMitadDeLaTarifaReducida() {
        Taquilla taquilla = new Taquilla();

        assertEquals(3.0, taquilla.calcularPrecio("ESTUDIANTE", 11), 0.001);
    }

    // --- Prueba que revela el bug: el texto no es un literal ---

    @Test
    void estudianteCuyoTextoNoEsUnLiteralTambienPagaTarifaReducida() {
        Taquilla taquilla = new Taquilla();
        // Simula un texto que llega del teclado o de un archivo
        String tipo = new String("ESTUDIANTE");

        assertEquals(6.0, taquilla.calcularPrecio(tipo, 30), 0.001);
    }
}