package com.pedrocarranza.tresenraya;

import com.pedrocarranza.tresenraya.ui.TresEnRayaApp;
import javafx.application.Application;

/**
 * Punto de entrada seguro para el empaquetado de JavaFX.
 * Lanza la aplicacion grafica sin exponer clases de JavaFX en el mainClass.
 */
public class Launcher {

    public static void main(String[] args) {
        Application.launch(TresEnRayaApp.class, args);
    }
}
