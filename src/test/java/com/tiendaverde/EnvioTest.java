package com.tiendaverde;

import com.tiendaverde.practicas.Envio;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnvioTest {

    @Test
    void paqueteLigeroNoUrgentePagaTarifaBasica() {
        assertEquals(3.5, Envio.calcularCoste(2, false), 0.001);
    }

    @Test
    void justoPorDebajoDeCincoKilosSigueSiendoLigero() {
        assertEquals(3.5, Envio.calcularCoste(4.99, false), 0.001);
    }

    @Test
    void cincoKilosExactosPasanATarifaMedia() {
        assertEquals(6.0, Envio.calcularCoste(5, false), 0.001);
    }

    @Test
    void justoPorDebajoDeVeinteKilosSigueSiendoMedio() {
        assertEquals(6.0, Envio.calcularCoste(19.99, false), 0.001);
    }

    @Test
    void veinteKilosExactosPasanATarifaPesada() {
        assertEquals(10.0, Envio.calcularCoste(20, false), 0.001);
    }

    @Test
    void paqueteLigeroUrgenteSumaSuplemento() {
        assertEquals(7.5, Envio.calcularCoste(2, true), 0.001);
    }

    @Test
    void paqueteMedioUrgenteSumaSuplemento() {
        assertEquals(10.0, Envio.calcularCoste(5, true), 0.001);
    }

    @Test
    void paquetePesadoUrgenteSumaSuplemento() {
        assertEquals(14.0, Envio.calcularCoste(20, true), 0.001);
    }
}