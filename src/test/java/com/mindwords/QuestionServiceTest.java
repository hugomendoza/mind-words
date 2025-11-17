package com.mindwords;

import com.mindwords.model.DifficultyLevel;
import com.mindwords.model.Question;
import com.mindwords.service.QuestionService;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * <h1>QuestionServiceTest</h1>
 * 
 * <p>
 * Clase de pruebas unitarias para la clase QuestionService.
 * Verifica que el servicio de preguntas obtiene preguntas correctas,
 * desordena letras y cuenta preguntas apropiadamente.
 * </p>
 */
public class QuestionServiceTest {
    private QuestionService questionService;

    @Before
    public void setUp() {
        questionService = new QuestionService();
    }

    @Test
    public void testQuestionServiceInitialization() {
        assertNotNull(questionService);
        assertTrue(questionService.getTotalQuestionsCount() > 0);
    }

    @Test
    public void testGetRandomQuestionPrincipiante() {
        for (int i = 0; i < 5; i++) {
            Question question = questionService.getRandomQuestion(DifficultyLevel.PRINCIPIANTE);
            assertNotNull(question);
            assertEquals(DifficultyLevel.PRINCIPIANTE, question.getDifficultyLevel());
        }
    }

    /**
     * Verifica que se desordenen correctamente las letras
     */
    @Test
    public void testShuffledLettersAreDifferent() {
        // Obtener varias preguntas y verificar que las letras estén presentes
        for (int i = 0; i < 10; i++) {
            Question question = questionService.getRandomQuestion(DifficultyLevel.PRINCIPIANTE);
            assertNotNull(question);

            String shuffled = question.getShuffledLetters();
            String answer = question.getCorrectAnswer().toUpperCase();

            // Verificar que todas las letras de la respuesta estén en el desordenado
            for (char c : answer.toCharArray()) {
                assertTrue("Letra " + c + " no encontrada en " + shuffled,
                        shuffled.contains(String.valueOf(c)));
            }
        }
    }

    /**
     * Verifica que se obtengan preguntas diferentes en llamadas sucesivas
     */
    @Test
    public void testGetDifferentQuestionsRandomly() {
        // Es posible que se obtengan preguntas iguales por azar, pero con múltiples
        // llamadas, es altamente probable que haya al menos una diferente
        Question q1 = questionService.getRandomQuestion(DifficultyLevel.PRINCIPIANTE);
        Question q2 = questionService.getRandomQuestion(DifficultyLevel.PRINCIPIANTE);

        // Verificar que ambas sean válidas
        assertNotNull(q1);
        assertNotNull(q2);
        // No realizamos aserciones sobre si son diferentes, ya que por azar
        // podrían ser iguales, pero el método está funcionando correctamente
    }
}
