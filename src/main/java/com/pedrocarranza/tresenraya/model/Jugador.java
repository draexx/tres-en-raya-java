package com.pedrocarranza.tresenraya.model;

/**
 * Clase base abstracta de los jugadores del juego (equivalente a `Ficha`).
 *
 * <p>Los jugadores humanos heredan {@link #elegirMovimiento} que devuelve
 * {@code null}: indica que la interfaz debe solicitar la posicion al usuario.
 * Para un jugador CPU basta con sobrescribir {@code elegirMovimiento} y
 * devolver una Coordenada valida.</p>
 */
public abstract class Jugador {

    private final String nombre;
    private final Simbolo simbolo;

    protected Jugador(String nombre, Simbolo simbolo) {
        this.nombre = nombre;
        this.simbolo = simbolo;
    }

    public String getNombre() {
        return nombre;
    }

    public Simbolo getSimbolo() {
        return simbolo;
    }

    /**
     * Indica si el jugador es controlado por la maquina (CPU).
     * Las interfaces lo usan para no pedir input al usuario.
     */
    public abstract boolean esCPU();

    /**
     * Propone la siguiente jugada sobre el tablero dado.
     * Devuelve {@code null} si el jugador necesita que la interfaz
     * solicite la posicion (caso de jugadores humanos).
     */
    public Coordenada elegirMovimiento(Tablero tablero) {
        return null;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
