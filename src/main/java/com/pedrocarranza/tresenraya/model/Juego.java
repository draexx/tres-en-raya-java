package com.pedrocarranza.tresenraya.model;

/**
 * Agrupa los dos jugadores y el tablero de una sesion de juego.
 * Equivalente a la clase `Juego` de logic.py.
 *
 * <p>Cada llamada a {@link #nuevaPartida()} reinicia el tablero y
 * devuelve una nueva {@link Partida} (maquina de estados).</p>
 */
public class Juego {

    private final Jugador jugador1;
    private final Jugador jugador2;
    private Tablero tablero;

    public Juego() {
        this(new JugadorHumano("Jugador X", Simbolo.X),
                new JugadorHumano("Jugador O", Simbolo.O));
    }

    public Juego(Jugador jugador1, Jugador jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.tablero = new Tablero();
    }

    public Jugador getJugador1() {
        return jugador1;
    }

    public Jugador getJugador2() {
        return jugador2;
    }

    public Tablero getTablero() {
        return tablero;
    }

    /**
     * Devuelve el siguiente jugador en el turno.
     */
    public Jugador cambiarTurno(Jugador jugador) {
        return jugador == jugador1 ? jugador2 : jugador1;
    }

    /**
     * Indica si el jugador indicado tiene una linea completa en el tablero.
     */
    public boolean ganadorJuego(Jugador jugador) {
        return tablero.ganador() == jugador.getSimbolo();
    }

    /**
     * Reinicia el tablero y crea una nueva partida.
     */
    public Partida nuevaPartida() {
        tablero = new Tablero();
        return new Partida(this);
    }
}
