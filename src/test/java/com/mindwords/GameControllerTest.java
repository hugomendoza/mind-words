package com.mindwords;

import com.mindwords.controller.GameController;
import com.mindwords.model.DifficultyLevel;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * <h1>GameControllerTest</h1>
 * 
 * <p>
 * Clase de pruebas unitarias para la clase GameController.
 * Verifica que el controlador inicia sesiones, verifica respuestas y
 * gestiona el flujo del juego correctamente.
 * </p>
 */
public class GameControllerTest {
    private GameController gameController;

    @Before
    public void setUp() {
        gameController = new GameController();
    }

    @Test
    public void testStartNewGame() {
        boolean started = gameController.startNewGame(DifficultyLevel.PRINCIPIANTE);
        assertTrue(started);
        assertNotNull(gameController.getGameSession());
        assertEquals(DifficultyLevel.PRINCIPIANTE, gameController.getCurrentDifficultyLevel());
    }

    @Test
    public void testCheckAnswer() {
        gameController.startNewGame(DifficultyLevel.PRINCIPIANTE);

        String correctAnswer = gameController.getCurrentCorrectAnswer();
        assertTrue(gameController.checkAnswer(correctAnswer));
        assertFalse(gameController.checkAnswer("respuestaincorrecta"));
    }

    @Test
    public void testGetAttemptsRemaining() {
        gameController.startNewGame(DifficultyLevel.PRINCIPIANTE);

        assertEquals(3, gameController.getAttemptsRemaining());

        gameController.processFailedAttempt();
        assertEquals(2, gameController.getAttemptsRemaining());
    }

    @Test
    public void testGetCurrentClue() {
        gameController.startNewGame(DifficultyLevel.PRINCIPIANTE);

        String clue = gameController.getCurrentClue();
        assertNotNull(clue);
        assertFalse(clue.isEmpty());
    }

    @Test
    public void testGetShuffledLetters() {
        gameController.startNewGame(DifficultyLevel.PRINCIPIANTE);

        String shuffledLetters = gameController.getShuffledLetters();
        assertNotNull(shuffledLetters);
        assertFalse(shuffledLetters.isEmpty());
    }

    @Test
    public void testGetCurrentCorrectAnswer() {
        gameController.startNewGame(DifficultyLevel.PRINCIPIANTE);

        String answer = gameController.getCurrentCorrectAnswer();
        assertNotNull(answer);
        assertFalse(answer.isEmpty());
    }

    @Test
    public void testGetCurrentDifficultyLevel() {
        gameController.startNewGame(DifficultyLevel.AVANZADO);

        assertEquals(DifficultyLevel.AVANZADO, gameController.getCurrentDifficultyLevel());
    }
}
