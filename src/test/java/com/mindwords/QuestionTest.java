package com.mindwords;

import com.mindwords.model.DifficultyLevel;
import com.mindwords.model.Question;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * <h1>QuestionTest</h1>
 * 
 * <p>
 * Clase de pruebas unitarias para la clase Question.
 * Verifica que las preguntas se creen correctamente y que la verificación
 * de respuestas funcione como se espera.
 * </p>
 */
public class QuestionTest {
    private Question question;

    @Before
    public void setUp() {
        question = new Question(
                "En matemática, este es el resultado de una adición",
                "suma",
                "AMUS",
                DifficultyLevel.PRINCIPIANTE);
    }

    @Test
    public void testCorrectAnswer() {
        assertTrue(question.isCorrectAnswer("suma"));
    }

    @Test
    public void testCorrectAnswerCaseInsensitive() {
        assertTrue(question.isCorrectAnswer("SUMA"));
        assertTrue(question.isCorrectAnswer("Suma"));
        assertTrue(question.isCorrectAnswer("SuMa"));
    }

    @Test
    public void testIncorrectAnswer() {
        assertFalse(question.isCorrectAnswer("resta"));
        assertFalse(question.isCorrectAnswer("multiplicacion"));
    }

}
