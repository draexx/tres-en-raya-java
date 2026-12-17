package com.pedrocarranza.tresenraya.model;

/**
 * Simbolo de una casilla: X, O o casilla vacia.
 */
public enum Simbolo {
    X("X"),
    O("O"),
    VACIO(" ");

    private final String texto;

    Simbolo(String texto) {
        this.texto = texto;
    }

    @Override
    public String toString() {
        return texto;
    }

    public Simbolo rival() {
        return this == X ? O : this == O ? X : VACIO;
    }
}
