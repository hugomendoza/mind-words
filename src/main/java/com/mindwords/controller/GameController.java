package com.mindwords.controller;

import com.mindwords.model.DifficultyLevel;
import com.mindwords.model.GameSession;
import com.mindwords.service.GameService;

/**
 * <strong>GameController</strong>
 * 
 * <p>
 * Controlador principal que actúa como intermediario entre la vista y los
 * servicios de negocio.
 * Este controlador gestiona la comunicación entre la interfaz de usuario y la
 * lógica del juego,
 * coordinando todas las acciones que el jugador realiza durante una sesión de
 * MindWords.
 * </p>
 * 
 */
public class GameController {
    private GameService gameService;
    private GameSession gameSession;

    public GameController() {
        this.gameService = new GameService();
    }

    /**
     * Inicia una nueva sesión de juego con el nivel de dificultad especificado
     * 
     * @param difficultyLevel el nivel de dificultad seleccionado
     * @return true si la sesión se creó exitosamente, false en caso contrario
     */
    public boolean startNewGame(DifficultyLevel difficultyLevel) {
        this.gameSession = gameService.createGameSession(difficultyLevel);
        return this.gameSession != null && this.gameSession.getCurrentQuestion() != null;
    }

    /**
     * Verifica la respuesta proporcionada por el jugador durante el juego
     * 
     * @param answer la respuesta ingresada por el jugador
     * @return true si la respuesta es correcta, false en caso contrario
     */
    public boolean checkAnswer(String answer) {
        if (gameSession == null) {
            return false;
        }
        return gameService.verifyAnswer(gameSession, answer);
    }

    /**
     * Procesa una respuesta correcta y carga la siguiente pregunta
     * 
     * @return true si se cargó exitosamente la siguiente pregunta, false en caso
     *         contrario
     */
    public boolean processCorrectAnswer() {
        if (gameSession == null) {
            return false;
        }
        return gameService.handleCorrectAnswer(gameSession);
    }

    /**
     * Procesa un intento fallido cuando el tiempo se agota
     * 
     * @return true si hay intentos disponibles y se cargó la siguiente pregunta,
     *         false si no hay más intentos
     */
    public boolean processFailedAttempt() {
        if (gameSession == null) {
            return false;
        }
        return gameService.handleFailedAttempt(gameSession);
    }

    public void updateTime() {
        if (gameSession != null) {
            gameService.incrementTime(gameSession);
        }
    }

    /**
     * Verifica si el tiempo límite ha sido alcanzado
     * 
     * @return true si el tiempo límite ha sido alcanzado, false en caso contrario
     */
    public boolean isTimeUp() {
        if (gameSession == null) {
            return false;
        }
        return gameService.isTimeLimitReached(gameSession);
    }

    /**
     * Obtiene el tiempo restante en segundos
     * 
     * @return el tiempo restante, o 0 si no hay sesión activa
     */
    public long getTimeRemaining() {
        if (gameSession == null) {
            return 0;
        }
        return gameService.getTimeRemaining(gameSession);
    }

    /**
     * Obtiene la puntuación actual del jugador
     * 
     * @return la puntuación actual, o 0 si no hay sesión activa
     */
    public int getCurrentScore() {
        if (gameSession == null) {
            return 0;
        }
        return gameService.getCurrentScore(gameSession);
    }

    /**
     * Obtiene el número de intentos restantes
     * 
     * @return el número de intentos restantes, o 0 si no hay sesión activa
     */
    public int getAttemptsRemaining() {
        if (gameSession == null) {
            return 0;
        }
        return gameService.getAttemptsRemaining(gameSession);
    }

    /**
     * Verifica si hay intentos disponibles
     * 
     * @return true si hay intentos disponibles, false en caso contrario
     */
    public boolean hasAttemptsRemaining() {
        if (gameSession == null) {
            return false;
        }
        return gameService.hasAttemptsRemaining(gameSession);
    }

    /**
     * Obtiene la pista de la pregunta actual
     * 
     * @return la pista, o null si no hay pregunta activa
     */
    public String getCurrentClue() {
        if (gameSession == null || gameSession.getCurrentQuestion() == null) {
            return null;
        }
        return gameSession.getCurrentQuestion().getClue();
    }

    /**
     * Obtiene las letras desordenadas de la pregunta actual
     * 
     * @return las letras desordenadas, o null si no hay pregunta activa
     */
    public String getShuffledLetters() {
        if (gameSession == null || gameSession.getCurrentQuestion() == null) {
            return null;
        }
        return gameSession.getCurrentQuestion().getShuffledLetters();
    }

    /**
     * Obtiene la respuesta correcta de la pregunta actual (para propósitos de
     * prueba)
     * 
     * @return la respuesta correcta, o null si no hay pregunta activa
     */
    public String getCurrentCorrectAnswer() {
        if (gameSession == null || gameSession.getCurrentQuestion() == null) {
            return null;
        }
        return gameSession.getCurrentQuestion().getCorrectAnswer();
    }

    /**
     * Obtiene el nivel de dificultad actual
     * 
     * @return el nivel de dificultad, o null si no hay sesión activa
     */
    public DifficultyLevel getCurrentDifficultyLevel() {
        if (gameSession == null) {
            return null;
        }
        return gameSession.getDifficultyLevel();
    }

    /**
     * Obtiene la sesión de juego actual (para propósitos de prueba)
     * 
     * @return la sesión de juego actual
     */
    public GameSession getGameSession() {
        return gameSession;
    }
}
