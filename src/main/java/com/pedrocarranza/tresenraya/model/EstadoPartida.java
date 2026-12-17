package com.pedrocarranza.tresenraya.model;

/**
 * Estado posible de una partida.
 * Equivale a los estados de `Partida` en logic.py:
 * en_curso, victoria, empate, movimiento_invalido, esperando_jugador.
 */
public enum EstadoPartida {
    EN_CURSO,
    VICTORIA,
    EMPATE,
    MOVIMIENTO_INVALIDO,
    ESPERANDO_JUGADOR
}
