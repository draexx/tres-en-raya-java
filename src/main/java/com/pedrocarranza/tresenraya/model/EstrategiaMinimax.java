package com.pedrocarranza.tresenraya.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Estrategia dificil: algoritmo Minimax con poda alfa-beta.
 * Juega de forma optima: nunca pierde y gana siempre que puede.
 *
 * <p>Como en la version Python, si hay varias jugadas igual de buenas
 * elige una al azar entre ellas.</p>
 */
public class EstrategiaMinimax implements EstrategiaCPU {

    private static final int VICTORIA = 10;

    private final Random aleatorio;

    public EstrategiaMinimax() {
        this(new Random());
    }

    public EstrategiaMinimax(Random aleatorio) {
        this.aleatorio = aleatorio;
    }

    @Override
    public Coordenada elegirMovimiento(Tablero tablero, Simbolo simbolo) {
        int mejorPuntuacion = Integer.MIN_VALUE;
        List<Coordenada> mejoresJugadas = new ArrayList<>();

        for (Coordenada jugada : tablero.celdasVacias()) {
            Tablero copia = tablero.clonar();
            copia.colocar(jugada, simbolo);
            int puntuacion = minimax(copia, simbolo.rival(), 0,
                    Integer.MIN_VALUE, Integer.MAX_VALUE, simbolo);
            if (puntuacion > mejorPuntuacion) {
                mejorPuntuacion = puntuacion;
                mejoresJugadas.clear();
                mejoresJugadas.add(jugada);
            } else if (puntuacion == mejorPuntuacion) {
                mejoresJugadas.add(jugada);
            }
        }
        return mejoresJugadas.get(aleatorio.nextInt(mejoresJugadas.size()));
    }

    /**
     * Evaluacion minimax con poda alfa-beta.
     * El jugador {@code simboloMaximizador} intenta maximizar; su rival minimiza.
     */
    private int minimax(Tablero tablero, Simbolo turno, int profundidad,
                        int alfa, int beta, Simbolo simboloMaximizador) {
        Simbolo ganador = tablero.ganador();
        if (ganador == simboloMaximizador) {
            return VICTORIA - profundidad;
        }
        if (ganador != Simbolo.VACIO) {
            return profundidad - VICTORIA;
        }
        if (tablero.estaLlena()) {
            return 0;
        }

        boolean esMaximizador = turno == simboloMaximizador;
        int mejor = esMaximizador ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        for (Coordenada jugada : tablero.celdasVacias()) {
            Tablero copia = tablero.clonar();
            copia.colocar(jugada, turno);
            int puntuacion = minimax(copia, turno.rival(), profundidad + 1,
                    alfa, beta, simboloMaximizador);
            if (esMaximizador) {
                mejor = Math.max(mejor, puntuacion);
                alfa = Math.max(alfa, mejor);
            } else {
                mejor = Math.min(mejor, puntuacion);
                beta = Math.min(beta, mejor);
            }
            if (beta <= alfa) {
                break;
            }
        }
        return mejor;
    }
}
