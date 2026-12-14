package com.tiendaverde;

import com.tiendaverde.practicas.Cupon;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CuponTest {

    @Test
    void cuponPorcentajeDescuentaUnQuincePorCiento() {
        assertEquals(85.0, Cupon.aplicar(100, "PORCENTAJE"), 0.001);
    }

    @Test
    void cuponFijoDescuentaCincoEuros() {
        assertEquals(95.0, Cupon.aplicar(100, "FIJO"), 0.001);
    }

    @Test
    void cuponFijoNuncaDejaElImporteNegativo() {
        assertEquals(0.0, Cupon.aplicar(3, "FIJO"), 0.001);
    }

    @Test
    void cuponFijoConImporteIgualAlDescuentoDaCero() {
        assertEquals(0.0, Cupon.aplicar(5, "FIJO"), 0.001);
    }

    @Test
    void cuponDeEnvioNoCambiaElImporte() {
        assertEquals(100.0, Cupon.aplicar(100, "ENVIO"), 0.001);
    }

    @Test
    void tipoDesconocidoNoCambiaElImporte() {
        assertEquals(100.0, Cupon.aplicar(100, "OTRO"), 0.001);
    }

    @Test
    void tipoEnMinusculasNoSeReconoce() {
        assertEquals(100.0, Cupon.aplicar(100, "porcentaje"), 0.001);
    }
}