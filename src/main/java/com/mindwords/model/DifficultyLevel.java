package com.mindwords.model;

/**
 * <strong>DifficultyLevel</strong>
 * 
 * <p>
 * Enumeración que define los niveles de dificultad disponibles en el juego
 * MindWords.
 * Cada nivel de dificultad tiene un rango de letras asociado que determina la
 * complejidad
 * de las palabras que el jugador deberá resolver.
 * </p>
 * 
 * <p>
 * Los niveles disponibles son:
 * </p>
 * <ul>
 * <li><strong>PRINCIPIANTE:</strong> Palabras de 4 a 5 letras</li>
 * <li><strong>INTERMEDIO:</strong> Palabras de 6 a 7 letras</li>
 * <li><strong>AVANZADO:</strong> Palabras de 7 a 8 letras</li>
 * </ul>
 */
public enum DifficultyLevel {
    PRINCIPIANTE(4, 5),
    INTERMEDIO(6, 7),
    AVANZADO(7, 8);

    private final int minLetters;
    private final int maxLetters;

    /**
     * Constructor de la enumeración DifficultyLevel
     * 
     * @param minLetters número mínimo de letras
     * @param maxLetters número máximo de letras
     */
    DifficultyLevel(int minLetters, int maxLetters) {
        this.minLetters = minLetters;
        this.maxLetters = maxLetters;
    }

    /**
     * Obtiene el número mínimo de letras para este nivel de dificultad
     * 
     * @return número mínimo de letras
     */
    public int getMinLetters() {
        return minLetters;
    }

    /**
     * Obtiene el número máximo de letras para este nivel de dificultad
     * 
     * @return número máximo de letras
     */
    public int getMaxLetters() {
        return maxLetters;
    }
}
