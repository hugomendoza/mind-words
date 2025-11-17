package com.mindwords;

import com.mindwords.model.DifficultyLevel;
import com.mindwords.model.GameSession;
import com.mindwords.service.GameService;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * <h1>GameServiceTest</h1>
 * 
 * <p>
 * Clase de pruebas unitarias para la clase GameService.
 * Verifica que el servicio de juego crea sesiones, carga preguntas,
 * verifica respuestas y gestiona el estado del juego correctamente.
 * </p>
 */
public class GameServiceTest {
    private GameService gameService;

    @Before
    public void setUp() {
        gameService = new GameService();
    }

    @Test
    public void testCreateGameSession() {
        GameSession session = gameService.createGameSession(DifficultyLevel.PRINCIPIANTE);
        assertNotNull(session);
        assertEquals(DifficultyLevel.PRINCIPIANTE, session.getDifficultyLevel());
        assertEquals(0, session.getScore());
        assertEquals(3, session.getAttemptsRemaining());
        assertNotNull(session.getCurrentQuestion());
    }

    @Test
    public void testLoadNextQuestion() {
        GameSession session = gameService.createGameSession(DifficultyLevel.INTERMEDIO);
        assertNotNull(session.getCurrentQuestion());

        boolean loaded = gameService.loadNextQuestion(session);
        assertTrue(loaded);
        assertNotNull(session.getCurrentQuestion());
    }

    @Test
    public void testVerifyAnswerWithNullOrEmpty() {
        GameSession session = gameService.createGameSession(DifficultyLevel.PRINCIPIANTE);

        assertFalse(gameService.verifyAnswer(session, null));
        assertFalse(gameService.verifyAnswer(session, ""));
        assertFalse(gameService.verifyAnswer(session, "   "));
    }

    @Test
    public void testHandleFailedAttempt() {
        GameSession session = gameService.createGameSession(DifficultyLevel.PRINCIPIANTE);

        int attemptsBeforeFail = session.getAttemptsRemaining();
        boolean nextLoaded = gameService.handleFailedAttempt(session);

        assertTrue(nextLoaded);
        assertEquals(attemptsBeforeFail - 1, session.getAttemptsRemaining());
        assertEquals(0, session.getElapsedTime());
    }

    @Test
    public void testIncrementTime() {
        GameSession session = gameService.createGameSession(DifficultyLevel.PRINCIPIANTE);

        gameService.incrementTime(session);
        assertEquals(1, session.getElapsedTime());

        gameService.incrementTime(session);
        assertEquals(2, session.getElapsedTime());
    }

    @Test
    public void testGetTimeRemaining() {
        GameSession session = gameService.createGameSession(DifficultyLevel.PRINCIPIANTE);

        assertEquals(30, gameService.getTimeRemaining(session));

        gameService.incrementTime(session);
        gameService.incrementTime(session);
        assertEquals(28, gameService.getTimeRemaining(session));
    }

    @Test
    public void testGetAttemptsRemaining() {
        GameSession session = gameService.createGameSession(DifficultyLevel.PRINCIPIANTE);

        assertEquals(3, gameService.getAttemptsRemaining(session));

        gameService.handleFailedAttempt(session);
        assertEquals(2, gameService.getAttemptsRemaining(session));
    }

    @Test
    public void testIsTimeLimitReachedFalseAtStart() {
        GameSession session = gameService.createGameSession(DifficultyLevel.PRINCIPIANTE);

        assertFalse(gameService.isTimeLimitReached(session));
    }
}
