package com.pedrocarranza.tresenraya.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MinimaxTest {

    private final EstrategiaMinimax minimax = new EstrategiaMinimax();

    /**
     * Construye un tablero a partir de jugadas "f,c,S" (fila, columna, simbolo).
     * El orden de las jugadas no importa; el simbolo se indica explicitamente.
     */
    private Tablero tableroConJugadas(String... jugadas) {
        Tablero tablero = new Tablero();
        for (String j : jugadas) {
            String[] partes = j.split(",");
            Simbolo simbolo = partes[2].equals("X") ? Simbolo.X : Simbolo.O;
            tablero.colocar(new Coordenada(
                    Integer.parseInt(partes[0]), Integer.parseInt(partes[1])), simbolo);
        }
        return tablero;
    }

    @Test
    void ganaSiPuedeCompletarTresEnRaya() {
        // X tiene (0,0) y (0,1): la jugada optima es (0,2)
        Tablero tablero = tableroConJugadas("0,0,X", "1,0,O", "0,1,X", "1,1,O");
        assertEquals(new Coordenada(0, 2), minimax.elegirMovimiento(tablero, Simbolo.X));
    }

    @Test
    void bloqueaAmenazaDelRival() {
        // O tiene (1,0) y (1,1) y amenaza ganar en (1,2): X debe bloquear ahi.
        // X no tiene victoria inmediata ((0,0) y (2,2) no forman linea).
        Tablero tablero = tableroConJugadas("0,0,X", "1,0,O", "2,2,X", "1,1,O");
        assertEquals(new Coordenada(1, 2), minimax.elegirMovimiento(tablero, Simbolo.X));
    }

    @Test
    void priorizaGanarSobreBloquear() {
        // X puede ganar en (2,2) con la diagonal, aunque O amenace en fila 0.
        // X: (0,0),(1,1); falta (2,2). O: (0,1),(0,2)? (0,1)+(0,2) no son 3, O no amenaza aun.
        // Escenario: X gana en (0,2) con fila; O amenaza en columna 1 con (1,1) tomada por X -> no.
        // Usamos: X tiene (0,0),(0,1) -> gana en (0,2). O tiene (1,0),(2,0) -> amenazaria (??) no.
        // Mejor: X gana diagonal (0,0),(1,1) -> (2,2). O tiene (0,2),(1,2) amenazando (2,2) tambien!
        // Ambos quieren (2,2): es turno de X, X gana primero.
        Tablero tablero = tableroConJugadas(
                "0,0,X", "0,2,O", "1,1,X", "1,2,O");
        // X juega (2,2) y completa diagonal -> victoria inmediata
        assertEquals(new Coordenada(2, 2), minimax.elegirMovimiento(tablero, Simbolo.X));
    }

    @Test
    void enTableroVacioJuegaCasillaValida() {
        Tablero tablero = new Tablero();
        Coordenada jugada = minimax.elegirMovimiento(tablero, Simbolo.O);
        assertTrue(tablero.esVacia(jugada));
    }

    @Test
    void nuncaDevuelveCasillaOcupada() {
        Tablero tablero = tableroConJugadas("0,0,X", "1,1,O", "2,2,X");
        Coordenada jugada = minimax.elegirMovimiento(tablero, Simbolo.O);
        assertTrue(tablero.esVacia(jugada));
    }
}
