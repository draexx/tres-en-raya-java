package com.pedrocarranza.tresenraya.model;

import java.util.List;
import java.util.Random;

/**
 * Estrategia facil: elige al azar entre las casillas disponibles.
 */
public class EstrategiaAleatoria implements EstrategiaCPU {

    private final Random aleatorio;

    public EstrategiaAleatoria() {
        this(new Random());
    }

    public EstrategiaAleatoria(Random aleatorio) {
        this.aleatorio = aleatorio;
    }

    @Override
    public Coordenada elegirMovimiento(Tablero tablero, Simbolo simbolo) {
        List<Coordenada> vacias = tablero.celdasVacias();
        if (vacias.isEmpty()) {
            throw new IllegalStateException("No hay movimientos disponibles");
        }
        return vacias.get(aleatorio.nextInt(vacias.size()));
    }
}
