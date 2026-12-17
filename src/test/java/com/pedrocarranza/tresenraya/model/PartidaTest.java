package com.pedrocarranza.tresenraya.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PartidaTest {

    private Juego juego;
    private Partida partida;

    @BeforeEach
    void setUp() {
        juego = new Juego(
                new JugadorHumano("Jugador 1", Simbolo.X),
                new JugadorHumano("Jugador 2", Simbolo.O));
        partida = juego.nuevaPartida();
    }

    @Test
    void comienzaConJugadorX() {
        assertEquals(Simbolo.X, partida.getJugadorActual().getSimbolo());
        assertEquals(EstadoPartida.EN_CURSO, partida.getEstado());
        assertEquals(0, partida.getMovimientos());
    }

    @Test
    void alternaTurnos() {
        partida.paso(new Coordenada(0, 0));
        assertEquals(Simbolo.O, partida.getJugadorActual().getSimbolo());
        partida.paso(new Coordenada(1, 1));
        assertEquals(Simbolo.X, partida.getJugadorActual().getSimbolo());
    }

    @Test
    void jugadaInvalidaNoCambiaTurno() {
        partida.paso(new Coordenada(0, 0));
        assertEquals(EstadoPartida.MOVIMIENTO_INVALIDO,
                partida.paso(new Coordenada(0, 0)));
        assertEquals(Simbolo.O, partida.getJugadorActual().getSimbolo());
        // Un movimiento valido posterior vuelve a EN_CURSO
        assertEquals(EstadoPartida.EN_CURSO, partida.paso(new Coordenada(1, 1)));
    }

    @Test
    void detectaVictoriaYGuardaGanador() {
        partida.paso(new Coordenada(0, 0));
        partida.paso(new Coordenada(1, 0));
        partida.paso(new Coordenada(0, 1));
        partida.paso(new Coordenada(1, 1));
        assertEquals(EstadoPartida.VICTORIA, partida.paso(new Coordenada(0, 2)));
        assertTrue(partida.estaTerminada());
        assertSame(juego.getJugador1(), partida.getGanador());
    }

    @Test
    void detectaEmpate() {
        // X O X
        // X O O
        // O X X
        partida.paso(new Coordenada(0, 0)); // X
        partida.paso(new Coordenada(0, 1)); // O
        partida.paso(new Coordenada(0, 2)); // X
        partida.paso(new Coordenada(1, 1)); // O
        partida.paso(new Coordenada(1, 0)); // X
        partida.paso(new Coordenada(1, 2)); // O
        partida.paso(new Coordenada(2, 1)); // X
        partida.paso(new Coordenada(2, 0)); // O
        assertEquals(EstadoPartida.EMPATE, partida.paso(new Coordenada(2, 2))); // X
        assertTrue(partida.estaTerminada());
        assertNull(partida.getGanador());
        assertEquals(9, partida.getMovimientos());
    }

    @Test
    void noSePuedeJugarDespuesDeTerminar() {
        partida.paso(new Coordenada(0, 0));
        partida.paso(new Coordenada(1, 0));
        partida.paso(new Coordenada(0, 1));
        partida.paso(new Coordenada(1, 1));
        partida.paso(new Coordenada(0, 2)); // X gana
        assertEquals(EstadoPartida.VICTORIA, partida.getEstado());
        assertEquals(EstadoPartida.VICTORIA, partida.paso(new Coordenada(2, 2)));
    }

    @Test
    void pasoSinPosicionConHumanoQuedaEsperandoJugador() {
        assertEquals(EstadoPartida.ESPERANDO_JUGADOR, partida.paso());
        assertEquals(Simbolo.X, partida.getJugadorActual().getSimbolo());
    }

    @Test
    void modoContraCPUJuegaAutomaticamente() {
        Juego vsCpu = new Juego(
                new JugadorHumano("Jugador", Simbolo.X),
                new JugadorCPU("CPU", Simbolo.O, JugadorCPU.Dificultad.FACIL));
        Partida p = vsCpu.nuevaPartida();
        assertFalse(p.esTurnoDeCPU());
        p.paso(new Coordenada(0, 0));
        assertTrue(p.esTurnoDeCPU());
        EstadoPartida estado = p.paso(); // la CPU elige su movimiento
        assertTrue(estado == EstadoPartida.EN_CURSO || estado == EstadoPartida.EMPATE
                || estado == EstadoPartida.VICTORIA);
        assertFalse(p.esTurnoDeCPU());
        assertEquals(2, p.getMovimientos());
    }

    @Test
    void nuevaPartidaReiniciaTableroPeroConservaJugadores() {
        partida.paso(new Coordenada(0, 0));
        partida.paso(new Coordenada(1, 1));
        Partida otra = juego.nuevaPartida();
        assertEquals(EstadoPartida.EN_CURSO, otra.getEstado());
        assertEquals(0, otra.getMovimientos());
        assertEquals(9, otra.getTablero().celdasVacias().size());
        assertSame(juego.getJugador1(), otra.getJugadorActual());
    }
}
