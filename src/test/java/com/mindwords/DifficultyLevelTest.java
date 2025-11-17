package com.mindwords;

import com.mindwords.model.DifficultyLevel;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * <h1>DifficultyLevelTest</h1>
 * 
 * <p>
 * Clase de pruebas unitarias para la enumeración DifficultyLevel.
 * Verifica que los niveles de dificultad se configuren correctamente con sus
 * respectivos rangos de letras.
 * </p>
 */
public class DifficultyLevelTest {
    @Test
    public void testPrincipianteDifficultyLevel() {
        assertEquals(4, DifficultyLevel.PRINCIPIANTE.getMinLetters());
        assertEquals(5, DifficultyLevel.PRINCIPIANTE.getMaxLetters());
    }

    @Test
    public void testIntermedioDifficultyLevel() {
        assertEquals(6, DifficultyLevel.INTERMEDIO.getMinLetters());
        assertEquals(7, DifficultyLevel.INTERMEDIO.getMaxLetters());
    }

    @Test
    public void testAvanzadoDifficultyLevel() {
        assertEquals(7, DifficultyLevel.AVANZADO.getMinLetters());
        assertEquals(8, DifficultyLevel.AVANZADO.getMaxLetters());
    }

    @Test
    public void testAllDifficultiesExist() {
        assertNotNull(DifficultyLevel.PRINCIPIANTE);
        assertNotNull(DifficultyLevel.INTERMEDIO);
        assertNotNull(DifficultyLevel.AVANZADO);
    }
}
