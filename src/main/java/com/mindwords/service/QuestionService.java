package com.mindwords.service;

import com.mindwords.model.DifficultyLevel;
import com.mindwords.model.Question;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <strong>QuestionService</strong>
 * 
 * <p>
 * Servicio encargado de gestionar todas las operaciones relacionadas con las
 * preguntas
 * del juego MindWords. Este servicio proporciona funcionalidades para obtener
 * preguntas
 * basadas en el nivel de dificultad, desordenar letras y verificar respuestas.
 * </p>
 */
public class QuestionService {
    private List<Question> questions;
    private Random random;

    public QuestionService() {
        this.random = new Random();
        this.questions = initializeQuestions();
    }

    /**
     * Inicializa la lista de preguntas con preguntas de diferentes niveles de
     * dificultad
     * Todas las preguntas tienen temática de cultura matemática
     * 
     * @return lista de preguntas inicializadas
     */
    private List<Question> initializeQuestions() {
        List<Question> questionList = new ArrayList<>();
        questionList.add(new Question(
                "En matemática, este es el resultado de una adición",
                "suma",
                shuffleLetters("suma"),
                DifficultyLevel.PRINCIPIANTE));

        questionList.add(new Question(
                "Figura geométrica de cuatro lados iguales",
                "cubo",
                shuffleLetters("cubo"),
                DifficultyLevel.PRINCIPIANTE));

        questionList.add(new Question(
                "Línea recta que une el centro con la circunferencia",
                "radio",
                shuffleLetters("radio"),
                DifficultyLevel.PRINCIPIANTE));

        questionList.add(new Question(
                "Ciencia que estudia las propiedades de los números",
                "algebra",
                shuffleLetters("algebra"),
                DifficultyLevel.INTERMEDIO));

        questionList.add(new Question(
                "Ángulo que mide 90 grados",
                "recto",
                shuffleLetters("recto"),
                DifficultyLevel.INTERMEDIO));

        questionList.add(new Question(
                "Rama de las matemáticas que estudia formas y espacios",
                "geometria",
                shuffleLetters("geometria"),
                DifficultyLevel.INTERMEDIO));
        questionList.add(new Question(
                "Persona que se dedica al estudio de las matemáticas",
                "matematico",
                shuffleLetters("matematico"),
                DifficultyLevel.AVANZADO));

        questionList.add(new Question(
                "Símbolo que representa una cantidad desconocida en álgebra",
                "variable",
                shuffleLetters("variable"),
                DifficultyLevel.AVANZADO));

        questionList.add(new Question(
                "Operación matemática que es inversa a la multiplicación",
                "division",
                shuffleLetters("division"),
                DifficultyLevel.AVANZADO));

        return questionList;
    }

    /**
     * Obtiene una pregunta aleatoria del nivel de dificultad especificado
     * 
     * @param difficultyLevel el nivel de dificultad deseado
     * @return una pregunta aleatoria del nivel especificado, o null si no hay
     *         disponibles
     */
    public Question getRandomQuestion(DifficultyLevel difficultyLevel) {
        List<Question> filteredQuestions = new ArrayList<>();

        for (Question question : questions) {
            if (question.getDifficultyLevel() == difficultyLevel) {
                filteredQuestions.add(question);
            }
        }

        if (filteredQuestions.isEmpty()) {
            return null;
        }

        int randomIndex = random.nextInt(filteredQuestions.size());
        return filteredQuestions.get(randomIndex);
    }

    /**
     * Desordena las letras de una palabra
     * 
     * @param word la palabra cuyos letras serán desordenadas
     * @return las letras de la palabra desordenadas
     */
    private String shuffleLetters(String word) {
        char[] letters = word.toCharArray();

        for (int i = letters.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            // Intercambiar
            char temp = letters[i];
            letters[i] = letters[j];
            letters[j] = temp;
        }

        return new String(letters).toUpperCase();
    }

    /**
     * Obtiene el número total de preguntas disponibles en el sistema
     * 
     * @return el número total de preguntas
     */
    public int getTotalQuestionsCount() {
        return questions.size();
    }

    /**
     * Obtiene el número de preguntas disponibles para un nivel de dificultad
     * específico
     * 
     * @param difficultyLevel el nivel de dificultad
     * @return el número de preguntas para ese nivel
     */
    public int getQuestionCountByDifficulty(DifficultyLevel difficultyLevel) {
        int count = 0;
        for (Question question : questions) {
            if (question.getDifficultyLevel() == difficultyLevel) {
                count++;
            }
        }
        return count;
    }
}
