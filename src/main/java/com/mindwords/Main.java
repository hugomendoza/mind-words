package com.mindwords;

import com.mindwords.view.GameView;

/**
 * <strong>Main</strong>
 * 
 * <p>
 * Clase principal que inicia la aplicación MindWords. Esta clase contiene el
 * método
 * main que arranca el flujo del juego.
 * </p>
 */
public class Main {

    /**
     * Método principal que inicia la aplicación
     * 
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        GameView gameView = new GameView();
        gameView.startGame();
    }
}
