package com.mindwords.model;

/**
 * <strong>GameSession</strong>
 * 
 * <p>
 * Clase que representa una sesión de juego en MindWords. Contiene información
 * sobre el estado actual del juego, incluyendo el nivel de dificultad
 * seleccionado,
 * la puntuación, los intentos disponibles, el tiempo transcurrido y la pregunta
 * actual.
 * </p>
 * 
 * <p>
 * Esta clase es esencial para mantener el estado del juego durante toda la
 * sesión
 * del jugador. Permite rastrear el progreso, los intentos disponibles y la
 * puntuación acumulada.
 * </p>
 */
public class GameSession {
    private DifficultyLevel difficultyLevel;
    private int score;
    private int attemptsRemaining;
    private Question currentQuestion;
    private long elapsedTime;
    private static final int TIME_LIMIT = 30;
    private static final int INITIAL_ATTEMPTS = 3;
    private static final int CORRECT_ANSWER_POINTS = 100;

    /**
     * Constructor que crea una nueva sesión de juego
     * 
     * @param difficultyLevel el nivel de dificultad elegido
     */
    public GameSession(DifficultyLevel difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
        this.score = 0;
        this.attemptsRemaining = INITIAL_ATTEMPTS;
        this.elapsedTime = 0;
    }

    /**
     * Obtiene el nivel de dificultad de la sesión
     * 
     * @return el nivel de dificultad
     */
    public DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    /**
     * Obtiene la puntuación actual de la sesión
     * 
     * @return la puntuación
     */
    public int getScore() {
        return score;
    }

    /**
     * Obtiene el número de intentos restantes
     * 
     * @return los intentos restantes
     */
    public int getAttemptsRemaining() {
        return attemptsRemaining;
    }

    /**
     * Obtiene la pregunta actual
     * 
     * @return la pregunta actual
     */
    public Question getCurrentQuestion() {
        return currentQuestion;
    }

    /**
     * Establece la pregunta actual
     * 
     * @param currentQuestion la nueva pregunta
     */
    public void setCurrentQuestion(Question currentQuestion) {
        this.currentQuestion = currentQuestion;
        this.elapsedTime = 0;
    }

    /**
     * Obtiene el tiempo transcurrido en segundos
     * 
     * @return el tiempo transcurrido
     */
    public long getElapsedTime() {
        return elapsedTime;
    }

    /**
     * Incrementa el tiempo transcurrido en un segundo
     */
    public void incrementElapsedTime() {
        this.elapsedTime++;
    }

    /**
     * Verifica si el tiempo límite ha sido alcanzado
     * 
     * @return true si se ha alcanzado el tiempo límite, false en caso contrario
     */
    public boolean isTimeLimitReached() {
        return elapsedTime >= TIME_LIMIT;
    }

    /**
     * Obtiene el tiempo restante en segundos
     * 
     * @return el tiempo restante
     */
    public long getTimeRemaining() {
        return Math.max(0, TIME_LIMIT - elapsedTime);
    }

    public void registerCorrectAnswer() {
        this.score += CORRECT_ANSWER_POINTS;
        this.elapsedTime = 0;
    }

    public void registerFailedAttempt() {
        this.attemptsRemaining--;
        this.elapsedTime = 0;
    }

    /**
     * Verifica si la sesión tiene más intentos disponibles
     * 
     * @return true si hay intentos disponibles, false en caso contrario
     */
    public boolean hasAttemptsRemaining() {
        return attemptsRemaining > 0;
    }

    /**
     * Obtiene el tiempo límite en segundos
     * 
     * @return el tiempo límite
     */
    public static int getTimeLimit() {
        return TIME_LIMIT;
    }

    @Override
    public String toString() {
        return "GameSession{" +
                "difficultyLevel=" + difficultyLevel +
                ", score=" + score +
                ", attemptsRemaining=" + attemptsRemaining +
                ", elapsedTime=" + elapsedTime +
                ", currentQuestion=" + currentQuestion +
                '}';
    }
}
