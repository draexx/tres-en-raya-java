package com.pedrocarranza.tresenraya.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Tablero de Tres en Raya: matriz 3x3 con validaciones y deteccion de ganador.
 */
public class Tablero {

    public static final int TAMANO = 3;

    private static final int[][] LINEAS = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // filas
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columnas
        {0, 4, 8}, {2, 4, 6}             // diagonales
    };

    private final Simbolo[][] celdas;

    public Tablero() {
        celdas = new Simbolo[TAMANO][TAMANO];
        for (int f = 0; f < TAMANO; f++) {
            for (int c = 0; c < TAMANO; c++) {
                celdas[f][c] = Simbolo.VACIO;
            }
        }
    }

    private Tablero(Simbolo[][] celdas) {
        this.celdas = celdas;
    }

    public Simbolo obtener(Coordenada coord) {
        return celdas[coord.fila()][coord.columna()];
    }

    public boolean esVacia(Coordenada coord) {
        return coord.esValida() && obtener(coord) == Simbolo.VACIO;
    }

    /**
     * Coloca un simbolo en la casilla. Devuelve false si la jugada es invalida.
     */
    public boolean colocar(Coordenada coord, Simbolo simbolo) {
        if (!esVacia(coord) || simbolo == Simbolo.VACIO) {
            return false;
        }
        celdas[coord.fila()][coord.columna()] = simbolo;
        return true;
    }

    /**
     * Devuelve el simbolo ganador (X u O) o VACIO si no hay linea completa.
     */
    public Simbolo ganador() {
        for (int[] linea : LINEAS) {
            Simbolo primero = celdas[linea[0] / TAMANO][linea[0] % TAMANO];
            if (primero != Simbolo.VACIO && primero == celdas[linea[1] / TAMANO][linea[1] % TAMANO]
                    && primero == celdas[linea[2] / TAMANO][linea[2] % TAMANO]) {
                return primero;
            }
        }
        return Simbolo.VACIO;
    }

    public boolean estaLlena() {
        for (Simbolo[] fila : celdas) {
            for (Simbolo celda : fila) {
                if (celda == Simbolo.VACIO) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<Coordenada> celdasVacias() {
        List<Coordenada> vacias = new ArrayList<>();
        for (int f = 0; f < TAMANO; f++) {
            for (int c = 0; c < TAMANO; c++) {
                if (celdas[f][c] == Simbolo.VACIO) {
                    vacias.add(new Coordenada(f, c));
                }
            }
        }
        return vacias;
    }

    /**
     * Copia profunda del tablero, util para el algoritmo Minimax.
     */
    public Tablero clonar() {
        Simbolo[][] copia = new Simbolo[TAMANO][TAMANO];
        for (int f = 0; f < TAMANO; f++) {
            System.arraycopy(celdas[f], 0, copia[f], 0, TAMANO);
        }
        return new Tablero(copia);
    }
}
