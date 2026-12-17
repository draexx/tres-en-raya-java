package com.pedrocarranza.tresenraya.model;

/**
 * Jugador humano: sus movimientos llegan desde la interfaz grafica.
 * {@link #elegirMovimiento} devuelve null (heredado de Jugador).
 */
public class JugadorHumano extends Jugador {

    public JugadorHumano(String nombre, Simbolo simbolo) {
        super(nombre, simbolo);
    }

    @Override
    public boolean esCPU() {
        return false;
    }
}
