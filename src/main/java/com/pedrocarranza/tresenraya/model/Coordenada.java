package com.pedrocarranza.tresenraya.model;

import java.util.Map;

/**
 * Coordenada de una casilla del tablero (0-indexada).
 * Equivalente al registro (fila, columna) de logic.py en Python.
 */
public record Coordenada(int fila, int columna) {

    /**
     * Codigos de posicion usados por la version de consola del juego original:
     * SI/SC/SD (superior), CI/CC/CD (central), II/IC/ID (inferior).
     */
    private static final Map<String, Coordenada> POSICIONES = Map.ofEntries(
            Map.entry("SI", new Coordenada(0, 0)), Map.entry("SC", new Coordenada(0, 1)),
            Map.entry("SD", new Coordenada(0, 2)),
            Map.entry("CI", new Coordenada(1, 0)), Map.entry("CC", new Coordenada(1, 1)),
            Map.entry("CD", new Coordenada(1, 2)),
            Map.entry("II", new Coordenada(2, 0)), Map.entry("IC", new Coordenada(2, 1)),
            Map.entry("ID", new Coordenada(2, 2))
    );

    public boolean esValida() {
        return fila >= 0 && fila < Tablero.TAMANO && columna >= 0 && columna < Tablero.TAMANO;
    }

    /**
     * Convierte un codigo tipo "CC" en una Coordenada.
     * Lanza IllegalArgumentException si el codigo no es valido.
     */
    public static Coordenada desdeCodigo(String codigo) {
        Coordenada coord = POSICIONES.get(codigo.strip().toUpperCase());
        if (coord == null) {
            throw new IllegalArgumentException("Posición inválida: '" + codigo + "'");
        }
        return coord;
    }

    /**
     * Codigo de posicion equivalente (inverso de {@link #desdeCodigo}).
     */
    public String aCodigo() {
        return POSICIONES.entrySet().stream()
                .filter(e -> e.getValue().equals(this))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow();
    }
}
