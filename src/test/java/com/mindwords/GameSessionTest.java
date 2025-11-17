package com.mindwords;

import com.mindwords.model.DifficultyLevel;
import com.mindwords.model.GameSession;
import com.mindwords.model.Question;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * <h1>GameSessionTest</h1>
 * 
 * <p>
 * Clase de pruebas unitarias para la clase GameSession.
 * Verifica que la sesión de juego mantenga correctamente el estado,
 * puntuación, intentos y tiempo.
 * </p>
 */
public class GameSessionTest {
    private GameSession gameSession;
    private Question question;

    @Before
    public void setUp() {
        gameSession = new GameSession(DifficultyLevel.PRINCIPIANTE);
        question = new Question(
                "Pista de prueba",
                "respuesta",
                "ATPSUER",
                DifficultyLevel.PRINCIPIANTE);
    }

    @Test
    public void testGameSessionCreation() {
        assertNotNull(gameSession);
        assertEquals(DifficultyLevel.PRINCIPIANTE, gameSession.getDifficultyLevel());
        assertEquals(0, gameSession.getScore());
        assertEquals(3, gameSession.getAttemptsRemaining());
        assertEquals(0, gameSession.getElapsedTime());
    }

    @Test
    public void testRegisterCorrectAnswer() {
        gameSession.registerCorrectAnswer();
        assertEquals(100, gameSession.getScore());

        gameSession.registerCorrectAnswer();
        assertEquals(200, gameSession.getScore());
    }

    /**
     * Verifica que el tiempo se incremente correctamente
     */
    @Test
    public void testIncrementElapsedTime() {
        assertEquals(0, gameSession.getElapsedTime());

        for (int i = 1; i <= 5; i++) {
            gameSession.incrementElapsedTime();
            assertEquals(i, gameSession.getElapsedTime());
        }
    }

    /**
     * Verifica que se pueda establecer una pregunta actual
     */
    @Test
    public void testSetCurrentQuestion() {
        assertNull(gameSession.getCurrentQuestion());

        gameSession.setCurrentQuestion(question);
        assertNotNull(gameSession.getCurrentQuestion());
        assertEquals(question, gameSession.getCurrentQuestion());

        // El tiempo debe reiniciarse al establecer una nueva pregunta
        gameSession.incrementElapsedTime();
        gameSession.setCurrentQuestion(question);
        assertEquals(0, gameSession.getElapsedTime());
    }

    /**
     * Verifica que el tiempo límite sea 30 segundos
     */
    @Test
    public void testTimeLimitConstant() {
        assertEquals(30, GameSession.getTimeLimit());
    }
}
