package com.pedrocarranza.tresenraya.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TableroTest {

    private Tablero tableroVacio() {
        return new Tablero();
    }

    @Test
    void tableroInicialEstaVacio() {
        Tablero tablero = tableroVacio();
        assertEquals(Simbolo.VACIO, tablero.ganador());
        assertFalse(tablero.estaLlena());
        assertEquals(9, tablero.celdasVacias().size());
    }

    @Test
    void colocarEnCasillaValida() {
        Tablero tablero = tableroVacio();
        assertTrue(tablero.colocar(new Coordenada(0, 0), Simbolo.X));
        assertEquals(Simbolo.X, tablero.obtener(new Coordenada(0, 0)));
    }

    @Test
    void noSePuedeColocarEnCasillaOcupada() {
        Tablero tablero = tableroVacio();
        tablero.colocar(new Coordenada(1, 1), Simbolo.O);
        assertFalse(tablero.colocar(new Coordenada(1, 1), Simbolo.X));
        assertEquals(Simbolo.O, tablero.obtener(new Coordenada(1, 1)));
    }

    @Test
    void noSePuedeColocarFueraDelTablero() {
        Tablero tablero = tableroVacio();
        assertFalse(tablero.colocar(new Coordenada(3, 0), Simbolo.X));
        assertFalse(tablero.colocar(new Coordenada(-1, 0), Simbolo.X));
        assertFalse(tablero.colocar(new Coordenada(0, 3), Simbolo.X));
    }

    @Test
    void noSePuedeColocarSimboloVacio() {
        Tablero tablero = tableroVacio();
        assertFalse(tablero.colocar(new Coordenada(0, 0), Simbolo.VACIO));
    }

    @Test
    void detectaVictoriaEnFila() {
        Tablero tablero = tableroVacio();
        tablero.colocar(new Coordenada(0, 0), Simbolo.X);
        tablero.colocar(new Coordenada(0, 1), Simbolo.X);
        tablero.colocar(new Coordenada(0, 2), Simbolo.X);
        assertEquals(Simbolo.X, tablero.ganador());
    }

    @Test
    void detectaVictoriaEnColumna() {
        Tablero tablero = tableroVacio();
        tablero.colocar(new Coordenada(0, 1), Simbolo.O);
        tablero.colocar(new Coordenada(1, 1), Simbolo.O);
        tablero.colocar(new Coordenada(2, 1), Simbolo.O);
        assertEquals(Simbolo.O, tablero.ganador());
    }

    @Test
    void detectaVictoriaEnDiagonal() {
        Tablero tablero = tableroVacio();
        tablero.colocar(new Coordenada(0, 0), Simbolo.X);
        tablero.colocar(new Coordenada(1, 1), Simbolo.X);
        tablero.colocar(new Coordenada(2, 2), Simbolo.X);
        assertEquals(Simbolo.X, tablero.ganador());
    }

    @Test
    void detectaVictoriaEnDiagonalInversa() {
        Tablero tablero = tableroVacio();
        tablero.colocar(new Coordenada(0, 2), Simbolo.O);
        tablero.colocar(new Coordenada(1, 1), Simbolo.O);
        tablero.colocar(new Coordenada(2, 0), Simbolo.O);
        assertEquals(Simbolo.O, tablero.ganador());
    }

    @Test
    void sinTresEnRayaNoHayGanador() {
        Tablero tablero = tableroVacio();
        tablero.colocar(new Coordenada(0, 0), Simbolo.X);
        tablero.colocar(new Coordenada(0, 1), Simbolo.O);
        tablero.colocar(new Coordenada(0, 2), Simbolo.X);
        assertEquals(Simbolo.VACIO, tablero.ganador());
    }

    @Test
    void detectaTableroLleno() {
        Tablero tablero = tableroVacio();
        Simbolo[] simbolos = {Simbolo.X, Simbolo.O, Simbolo.X,
                              Simbolo.O, Simbolo.X, Simbolo.O,
                              Simbolo.O, Simbolo.X, Simbolo.O};
        int i = 0;
        for (int f = 0; f < Tablero.TAMANO; f++) {
            for (int c = 0; c < Tablero.TAMANO; c++) {
                tablero.colocar(new Coordenada(f, c), simbolos[i++]);
            }
        }
        assertTrue(tablero.estaLlena());
        assertEquals(0, tablero.celdasVacias().size());
    }

    @Test
    void clonarEsIndependiente() {
        Tablero original = tableroVacio();
        original.colocar(new Coordenada(0, 0), Simbolo.X);
        Tablero copia = original.clonar();
        copia.colocar(new Coordenada(1, 1), Simbolo.O);
        assertEquals(Simbolo.VACIO, original.obtener(new Coordenada(1, 1)));
        assertEquals(Simbolo.O, copia.obtener(new Coordenada(1, 1)));
    }
}
