package com.pedrocarranza.tresenraya.model;

/**
 * Estrategia (Patron Strategy) que decide los movimientos de la CPU.
 */
public interface EstrategiaCPU {

    /**
     * Elige la proxima jugada para el simbolo indicado sobre el tablero dado.
     */
    Coordenada elegirMovimiento(Tablero tablero, Simbolo simbolo);
}
