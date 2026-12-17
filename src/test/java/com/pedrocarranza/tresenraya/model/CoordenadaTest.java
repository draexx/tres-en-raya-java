package com.pedrocarranza.tresenraya.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CoordenadaTest {

    @Test
    void desdeCodigoReconocePosiciones() {
        assertEquals(new Coordenada(0, 0), Coordenada.desdeCodigo("SI"));
        assertEquals(new Coordenada(0, 2), Coordenada.desdeCodigo("SD"));
        assertEquals(new Coordenada(1, 1), Coordenada.desdeCodigo("CC"));
        assertEquals(new Coordenada(2, 2), Coordenada.desdeCodigo("id")); // case-insensitive
    }

    @Test
    void desdeCodigoRechazaCodigosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> Coordenada.desdeCodigo("XX"));
        assertThrows(IllegalArgumentException.class, () -> Coordenada.desdeCodigo(""));
    }

    @Test
    void aCodigoEsInversoDeDesdeCodigo() {
        assertEquals("CC", new Coordenada(1, 1).aCodigo());
        assertEquals(new Coordenada(2, 0), Coordenada.desdeCodigo(new Coordenada(2, 0).aCodigo()));
    }
}
