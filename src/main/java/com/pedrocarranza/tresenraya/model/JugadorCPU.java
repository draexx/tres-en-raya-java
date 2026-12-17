package com.pedrocarranza.tresenraya.model;

import java.util.List;
import java.util.Random;

/**
 * Jugador controlado por la maquina (equivalente a `FichaCPU`).
 *
 * <p>La dificultad se indica con el enum {@link Dificultad}:
 * {@code FACIL} elige una casilla al azar; {@code DIFICIL} usa
 * Minimax con poda alfa-beta (juego imposible de ganar).</p>
 *
 * <p>Tambien admite inyectar directamente una {@link EstrategiaCPU}
 * (Patron Strategy) para niveles personalizados.</p>
 */
public class JugadorCPU extends Jugador {

    public enum Dificultad { FACIL, DIFICIL }

    private final Dificultad dificultad;
    private final EstrategiaCPU estrategia;

    public JugadorCPU(String nombre, Simbolo simbolo, Dificultad dificultad) {
        super(nombre, simbolo);
        this.dificultad = dificultad;
        this.estrategia = dificultad == Dificultad.FACIL
                ? new EstrategiaAleatoria()
                : new EstrategiaMinimax();
    }

    public JugadorCPU(String nombre, Simbolo simbolo, EstrategiaCPU estrategia) {
        super(nombre, simbolo);
        this.dificultad = null;
        this.estrategia = estrategia;
    }

    public Dificultad getDificultad() {
        return dificultad;
    }

    @Override
    public boolean esCPU() {
        return true;
    }

    @Override
    public Coordenada elegirMovimiento(Tablero tablero) {
        List<Coordenada> libres = tablero.celdasVacias();
        if (libres.isEmpty()) {
            return null;
        }
        return estrategia.elegirMovimiento(tablero, getSimbolo());
    }
}
