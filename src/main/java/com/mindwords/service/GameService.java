package com.mindwords.service;

import com.mindwords.model.DifficultyLevel;
import com.mindwords.model.GameSession;
import com.mindwords.model.Question;

/**
 * <strong>GameService</strong>
 * 
 * <p>
 * Servicio que gestiona la lógica general del juego MindWords. Este servicio es
 * responsable
 * de crear sesiones de juego, cargar preguntas, verificar respuestas y
 * controlar el flujo
 * del juego. Actúa como intermediario entre el controlador y otros servicios.
 * </p>
 */
public class GameService {
    private QuestionService questionService;

    public GameService() {
        this.questionService = new QuestionService();
    }

    /**
     * Crea una nueva sesión de juego con el nivel de dificultad especificado
     * 
     * @param difficultyLevel el nivel de dificultad seleccionado
     * @return una nueva sesión de juego
     */
    public GameSession createGameSession(DifficultyLevel difficultyLevel) {
        GameSession session = new GameSession(difficultyLevel);
        loadNextQuestion(session);
        return session;
    }

    /**
     * Carga la siguiente pregunta en la sesión de juego
     * 
     * @param session la sesión de juego actual
     * @return true si se cargó una pregunta exitosamente, false en caso contrario
     */
    public boolean loadNextQuestion(GameSession session) {
        Question question = questionService.getRandomQuestion(session.getDifficultyLevel());

        if (question == null) {
            return false;
        }

        session.setCurrentQuestion(question);
        return true;
    }

    /**
     * Verifica la respuesta proporcionada por el jugador y actualiza el estado de
     * la sesión
     * 
     * @param session la sesión de juego actual
     * @param answer  la respuesta proporcionada por el jugador
     * @return true si la respuesta es correcta, false en caso contrario
     */
    public boolean verifyAnswer(GameSession session, String answer) {
        if (session.getCurrentQuestion() == null || answer == null || answer.trim().isEmpty()) {
            return false;
        }

        return session.getCurrentQuestion().isCorrectAnswer(answer);
    }

    /**
     * Maneja una respuesta correcta: registra los puntos y prepara la siguiente
     * pregunta
     * 
     * @param session la sesión de juego actual
     * @return true si se cargó la siguiente pregunta, false si no hay más preguntas
     *         disponibles
     */
    public boolean handleCorrectAnswer(GameSession session) {
        session.registerCorrectAnswer();
        return loadNextQuestion(session);
    }

    /**
     * Maneja un intento fallido: decrementa los intentos y prepara la siguiente
     * pregunta
     * 
     * @param session la sesión de juego actual
     * @return true si hay intentos disponibles y se cargó la siguiente pregunta,
     *         false si no hay más intentos disponibles
     */
    public boolean handleFailedAttempt(GameSession session) {
        session.registerFailedAttempt();

        if (!session.hasAttemptsRemaining()) {
            return false;
        }

        return loadNextQuestion(session);
    }

    /**
     * Verifica si el tiempo límite ha sido alcanzado en la sesión actual
     * 
     * @param session la sesión de juego actual
     * @return true si se ha alcanzado el tiempo límite, false en caso contrario
     */
    public boolean isTimeLimitReached(GameSession session) {
        return session.isTimeLimitReached();
    }

    /**
     * Incrementa el tiempo transcurrido en la sesión actual
     * 
     * @param session la sesión de juego actual
     */
    public void incrementTime(GameSession session) {
        session.incrementElapsedTime();
    }

    /**
     * Obtiene el tiempo restante en segundos para la pregunta actual
     * 
     * @param session la sesión de juego actual
     * @return el tiempo restante en segundos
     */
    public long getTimeRemaining(GameSession session) {
        return session.getTimeRemaining();
    }

    /**
     * Obtiene la puntuación actual de la sesión
     * 
     * @param session la sesión de juego actual
     * @return la puntuación actual
     */
    public int getCurrentScore(GameSession session) {
        return session.getScore();
    }

    /**
     * Obtiene el número de intentos restantes
     * 
     * @param session la sesión de juego actual
     * @return el número de intentos restantes
     */
    public int getAttemptsRemaining(GameSession session) {
        return session.getAttemptsRemaining();
    }

    /**
     * Verifica si la sesión tiene más intentos disponibles
     * 
     * @param session la sesión de juego actual
     * @return true si hay intentos disponibles, false en caso contrario
     */
    public boolean hasAttemptsRemaining(GameSession session) {
        return session.hasAttemptsRemaining();
    }
}
