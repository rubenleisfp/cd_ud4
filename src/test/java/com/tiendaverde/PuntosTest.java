package com.tiendaverde;

import com.tiendaverde.practicas.Puntos;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PuntosTest {

    @Test
    void socioConCompraGrandeGana20Puntos() {
        assertEquals(20, Puntos.calcular(150, true));
    }

    @Test
    void socioConCompraPequenaGana10Puntos() {
        assertEquals(10, Puntos.calcular(50, true));
    }

    @Test
    void noSocioConCompraGrandeGana5Puntos() {
        assertEquals(5, Puntos.calcular(100, false));
    }

    @Test
    void noSocioConCompraPequenaNoGanaPuntos() {
        assertEquals(0, Puntos.calcular(99, false));
    }

    @Test
    void socioConExactamenteCienEurosCuentaComoCompraGrande() {
        assertEquals(20, Puntos.calcular(100, true));
    }

    @Test
    void socioConCasiCienEurosCuentaComoCompraPequena() {
        assertEquals(10, Puntos.calcular(99.99, true));
    }
}