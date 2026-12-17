package com.pedrocarranza.tresenraya.ui;

import com.pedrocarranza.tresenraya.model.Coordenada;
import com.pedrocarranza.tresenraya.model.EstadoPartida;
import com.pedrocarranza.tresenraya.model.Jugador;
import com.pedrocarranza.tresenraya.model.JugadorCPU;
import com.pedrocarranza.tresenraya.model.JugadorHumano;
import com.pedrocarranza.tresenraya.model.Juego;
import com.pedrocarranza.tresenraya.model.JugadorCPU.Dificultad;
import com.pedrocarranza.tresenraya.model.Partida;
import com.pedrocarranza.tresenraya.model.Simbolo;
import com.pedrocarranza.tresenraya.model.Tablero;
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Interfaz grafica del juego Tres en Raya (JavaFX, sin FXML).
 * Modos: 2 jugadores locales o contra CPU (facil / dificil con Minimax).
 * Mantiene un marcador de victorias/empates entre partidas, igual que
 * la version de consola del proyecto original.
 */
public class TresEnRayaApp extends Application {

    private enum ModoJuego { DOS_JUGADORES, CPU_FACIL, CPU_DIFICIL }

    private static final int TAMANO = 3;

    private final List<Button> botones = new ArrayList<>();
    private final ToggleGroup grupoModo = new ToggleGroup();
    private RadioButton rbDosJugadores;
    private RadioButton rbCpuFacil;
    private RadioButton rbCpuDificil;

    private Juego juego;
    private Partida partida;
    private Label estadoLabel;
    private Label marcadorLabel;
    private final Map<String, Integer> puntuacion = new HashMap<>();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Tres en Raya");

        rbDosJugadores = new RadioButton("2 Jugadores");
        rbCpuFacil = new RadioButton("Vs CPU (Fácil)");
        rbCpuDificil = new RadioButton("Vs CPU (Difícil)");
        rbDosJugadores.setToggleGroup(grupoModo);
        rbCpuFacil.setToggleGroup(grupoModo);
        rbCpuDificil.setToggleGroup(grupoModo);
        rbDosJugadores.setSelected(true);

        estadoLabel = new Label();
        estadoLabel.setId("estado-label");
        marcadorLabel = new Label();
        marcadorLabel.setId("marcador-label");

        GridPane tableroGrid = crearTablero();

        Button btnReiniciar = new Button("Nueva Partida");
        btnReiniciar.setId("btn-reiniciar");
        btnReiniciar.setOnAction(e -> nuevaPartida());

        Button btnNuevoJuego = new Button("Nuevo Juego (cambiar modo)");
        btnNuevoJuego.setId("btn-nuevo-juego");
        btnNuevoJuego.setOnAction(e -> nuevoJuego());

        HBox controles = new HBox(10, rbDosJugadores, rbCpuFacil, rbCpuDificil);
        controles.setAlignment(Pos.CENTER);
        controles.setPadding(new Insets(10));

        VBox raiz = new VBox(15, controles, estadoLabel, marcadorLabel,
                tableroGrid, btnReiniciar, btnNuevoJuego);
        raiz.setAlignment(Pos.CENTER);
        raiz.setPadding(new Insets(20));
        raiz.getStyleClass().add("raiz");

        Scene scene = new Scene(raiz);
        scene.getStylesheets().add(getClass().getResource("/com/pedrocarranza/tresenraya/styles.css").toExternalForm());
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        nuevoJuego();
    }

    private GridPane crearTablero() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(10));

        for (int f = 0; f < TAMANO; f++) {
            for (int c = 0; c < TAMANO; c++) {
                final int fila = f;
                final int columna = c;
                Button celda = new Button();
                celda.setMinSize(90, 90);
                celda.setId("celda-" + f + "-" + c);
                celda.getStyleClass().add("casilla");
                celda.setOnAction(e -> onCasillaClick(new Coordenada(fila, columna)));
                botones.add(celda);
                grid.add(celda, c, f);
            }
        }
        return grid;
    }

    private ModoJuego modoSeleccionado() {
        if (rbCpuDificil.isSelected()) {
            return ModoJuego.CPU_DIFICIL;
        }
        return rbCpuFacil.isSelected() ? ModoJuego.CPU_FACIL : ModoJuego.DOS_JUGADORES;
    }

    private Juego crearJuego(ModoJuego modo) {
        Jugador jugadorX = new JugadorHumano("Jugador 1", Simbolo.X);
        Jugador rival = switch (modo) {
            case DOS_JUGADORES -> new JugadorHumano("Jugador 2", Simbolo.O);
            case CPU_FACIL -> new JugadorCPU("CPU", Simbolo.O, Dificultad.FACIL);
            case CPU_DIFICIL -> new JugadorCPU("CPU", Simbolo.O, Dificultad.DIFICIL);
        };
        return new Juego(jugadorX, rival);
    }

    /**
     * Crea un nuevo Juego segun el modo elegido y pone el marcador a cero,
     * equivalente a la configuracion inicial de main_console.py.
     */
    private void nuevoJuego() {
        juego = crearJuego(modoSeleccionado());
        puntuacion.clear();
        puntuacion.put(juego.getJugador1().getNombre(), 0);
        puntuacion.put(juego.getJugador2().getNombre(), 0);
        puntuacion.put("empates", 0);
        nuevaPartida();
    }

    /**
     * Reinicia solo el tablero (nueva Partida del mismo Juego),
     * conservando el marcador acumulado.
     */
    private void nuevaPartida() {
        partida = juego.nuevaPartida();
        actualizarMarcador();
        actualizarTablero();
        actualizarEstado();
        turnoCPU();
    }

    private void registrarResultado() {
        if (partida.getGanador() != null) {
            puntuacion.merge(partida.getGanador().getNombre(), 1, Integer::sum);
        } else {
            puntuacion.merge("empates", 1, Integer::sum);
        }
    }

    private void onCasillaClick(Coordenada coord) {
        if (partida == null || partida.esTurnoDeCPU() || partida.estaTerminada()) {
            return;
        }
        EstadoPartida resultado = partida.paso(coord);
        if (resultado.name().equals("MOVIMIENTO_INVALIDO")) {
            return;
        }
        if (partida.estaTerminada()) {
            registrarResultado();
        }
        actualizarMarcador();
        actualizarTablero();
        actualizarEstado();
        turnoCPU();
    }

    /**
     * Si el turno es de la CPU, programa su movimiento con un pequeño retardo
     * para que el jugador humano pueda ver el estado intermedio.
     */
    private void turnoCPU() {
        if (partida != null && partida.esTurnoDeCPU()) {
            PauseTransition pausa = new PauseTransition(Duration.millis(400));
            pausa.setOnFinished(e -> {
                if (partida != null && partida.esTurnoDeCPU()) {
                    partida.paso();
                    if (partida.estaTerminada()) {
                        registrarResultado();
                    }
                    actualizarMarcador();
                    actualizarTablero();
                    actualizarEstado();
                    turnoCPU();
                }
            });
            pausa.play();
        }
    }

    private void actualizarTablero() {
        Tablero tablero = partida.getTablero();
        for (int i = 0; i < botones.size(); i++) {
            int fila = i / TAMANO;
            int columna = i % TAMANO;
            Button celda = botones.get(i);
            Simbolo simbolo = tablero.obtener(new Coordenada(fila, columna));
            celda.setText(simbolo == Simbolo.VACIO ? "" : simbolo.toString());
            celda.getStyleClass().removeAll("simbolo-x", "simbolo-o");
            if (simbolo != Simbolo.VACIO) {
                celda.getStyleClass().add(simbolo == Simbolo.X ? "simbolo-x" : "simbolo-o");
            }
            celda.setDisable(partida.estaTerminada());
        }
    }

    private void actualizarEstado() {
        switch (partida.getEstado()) {
            case VICTORIA -> estadoLabel.setText("¡Gana " + partida.getGanador().getNombre() + "!");
            case EMPATE -> estadoLabel.setText("¡Empate!");
            default -> {
                Jugador actual = partida.getJugadorActual();
                estadoLabel.setText("Turno de " + actual.getNombre() + " (" + actual.getSimbolo() + ")");
            }
        }
    }

    private void actualizarMarcador() {
        String j1 = juego.getJugador1().getNombre();
        String j2 = juego.getJugador2().getNombre();
        marcadorLabel.setText(j1 + ": " + puntuacion.getOrDefault(j1, 0)
                + "  |  " + j2 + ": " + puntuacion.getOrDefault(j2, 0)
                + "  |  Empates: " + puntuacion.getOrDefault("empates", 0));
    }
}
