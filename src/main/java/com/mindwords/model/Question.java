package com.mindwords.model;

/**
 * <strong>Question</strong>
 * 
 * <p>
 * Clase que representa una pregunta en el juego MindWords. Contiene información
 * sobre la pista (clue), la respuesta correcta, las letras desordenadas y el
 * nivel
 * de dificultad asociado a la pregunta.
 * </p>
 * 
 * <p>
 * Esta clase es fundamental para el juego, ya que encapsula los datos de cada
 * desafío que el jugador debe resolver. Las preguntas están basadas en la
 * temática
 * de cultura matemática.
 * </p>
 */
public class Question {
    private String clue;
    private String correctAnswer;
    private String shuffledLetters;
    private DifficultyLevel difficultyLevel;

    /**
     * Constructor completo de la clase Question
     * 
     * @param clue            la pista para resolver la pregunta
     * @param correctAnswer   la respuesta correcta
     * @param shuffledLetters las letras desordenadas
     * @param difficultyLevel el nivel de dificultad
     */
    public Question(String clue, String correctAnswer, String shuffledLetters, DifficultyLevel difficultyLevel) {
        this.clue = clue;
        this.correctAnswer = correctAnswer.toLowerCase();
        this.shuffledLetters = shuffledLetters;
        this.difficultyLevel = difficultyLevel;
    }

    /**
     * Obtiene la pista de la pregunta
     * 
     * @return la pista
     */
    public String getClue() {
        return clue;
    }

    /**
     * Establece la pista de la pregunta
     * 
     * @param clue la nueva pista
     */
    public void setClue(String clue) {
        this.clue = clue;
    }

    /**
     * Obtiene la respuesta correcta
     * 
     * @return la respuesta correcta en minúsculas
     */
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    /**
     * Establece la respuesta correcta
     * 
     * @param correctAnswer la nueva respuesta correcta
     */
    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer.toLowerCase();
    }

    /**
     * Obtiene las letras desordenadas
     * 
     * @return las letras desordenadas
     */
    public String getShuffledLetters() {
        return shuffledLetters;
    }

    /**
     * Establece las letras desordenadas
     * 
     * @param shuffledLetters las nuevas letras desordenadas
     */
    public void setShuffledLetters(String shuffledLetters) {
        this.shuffledLetters = shuffledLetters;
    }

    /**
     * Obtiene el nivel de dificultad
     * 
     * @return el nivel de dificultad
     */
    public DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    /**
     * Establece el nivel de dificultad
     * 
     * @param difficultyLevel el nuevo nivel de dificultad
     */
    public void setDifficultyLevel(DifficultyLevel difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    /**
     * Verifica si la respuesta proporcionada es correcta
     * 
     * @param answer la respuesta a verificar
     * @return true si la respuesta es correcta, false en caso contrario
     */
    public boolean isCorrectAnswer(String answer) {
        return this.correctAnswer.equalsIgnoreCase(answer);
    }

    @Override
    public String toString() {
        return "Question{" +
                "clue='" + clue + '\'' +
                ", correctAnswer='" + correctAnswer + '\'' +
                ", shuffledLetters='" + shuffledLetters + '\'' +
                ", difficultyLevel=" + difficultyLevel +
                '}';
    }
}
