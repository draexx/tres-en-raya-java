package com.pedrocarranza.tresenraya.model;

/**
 * Maquina de estados de una partida individual.
 * Equivalente a la clase `Partida` de logic.py.
 *
 * <p>Estados posibles de {@link #getEstado()}:
 * <ul>
 *   <li>{@link EstadoPartida#EN_CURSO}: la partida sigue.</li>
 *   <li>{@link EstadoPartida#VICTORIA}: alguien gano ({@link #getGanador()}).</li>
 *   <li>{@link EstadoPartida#EMPATE}: tablero lleno sin ganador.</li>
 *   <li>{@link EstadoPartida#MOVIMIENTO_INVALIDO}: el ultimo paso no se aplico.</li>
 *   <li>{@link EstadoPartida#ESPERANDO_JUGADOR}: el jugador actual debe indicar
 *       su movimiento (típico de jugadores humanos).</li>
 * </ul>
 */
public class Partida {

    private final Juego juego;
    private Jugador jugadorActual;
    private Jugador ganador;
    private EstadoPartida estado;
    private int movimientos;

    Partida(Juego juego) {
        this.juego = juego;
        this.jugadorActual = juego.getJugador1();
        this.estado = EstadoPartida.EN_CURSO;
        this.movimientos = 0;
    }

    public Juego getJuego() {
        return juego;
    }

    public Jugador getJugadorActual() {
        return jugadorActual;
    }

    public Jugador getGanador() {
        return ganador;
    }

    public EstadoPartida getEstado() {
        return estado;
    }

    public int getMovimientos() {
        return movimientos;
    }

    public Tablero getTablero() {
        return juego.getTablero();
    }

    public boolean estaTerminada() {
        return estado == EstadoPartida.VICTORIA || estado == EstadoPartida.EMPATE;
    }

    public boolean esTurnoDeCPU() {
        return !estaTerminada() && jugadorActual.esCPU();
    }

    /**
     * Avanza un movimiento delegando la eleccion en el jugador actual.
     * Equivalente a {@code paso()} en Python.
     */
    public EstadoPartida paso() {
        return paso(null);
    }

    /**
     * Avanza un movimiento en la coordenada indicada.
     * Si {@code posicion} es {@code null}, se delega en
     * {@code jugadorActual.elegirMovimiento(tablero)} (util para CPU);
     * si este devuelve null, el estado queda en ESPERANDO_JUGADOR.
     *
     * @return el nuevo estado de la partida
     */
    public EstadoPartida paso(Coordenada posicion) {
        if (estado == EstadoPartida.VICTORIA || estado == EstadoPartida.EMPATE) {
            return estado;
        }

        if (posicion == null) {
            posicion = jugadorActual.elegirMovimiento(juego.getTablero());
            if (posicion == null) {
                estado = EstadoPartida.ESPERANDO_JUGADOR;
                return estado;
            }
        }

        if (!juego.getTablero().colocar(posicion, jugadorActual.getSimbolo())) {
            estado = EstadoPartida.MOVIMIENTO_INVALIDO;
            return estado;
        }

        movimientos++;
        estado = EstadoPartida.EN_CURSO;

        if (juego.ganadorJuego(jugadorActual)) {
            estado = EstadoPartida.VICTORIA;
            ganador = jugadorActual;
        } else if (juego.getTablero().estaLlena()) {
            estado = EstadoPartida.EMPATE;
        } else {
            jugadorActual = juego.cambiarTurno(jugadorActual);
        }
        return estado;
    }
}
