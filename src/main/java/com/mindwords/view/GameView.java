package com.mindwords.view;

import com.mindwords.controller.GameController;
import com.mindwords.model.DifficultyLevel;
import java.util.Scanner;

/**
 * <strong>GameView</strong>
 * 
 * <p>
 * Clase que gestiona la presentación y la interacción del usuario a través de
 * la consola.
 * Esta vista es responsable de mostrar menús, preguntas, mensajes de estado y
 * capturar
 * las entradas del usuario durante el juego MindWords.
 * </p>
 */
public class GameView {
    private GameController controller;
    private Scanner scanner;
    private boolean gameRunning;

    public GameView() {
        this.controller = new GameController();
        this.scanner = new Scanner(System.in);
        this.gameRunning = true;
    }

    public void startGame() {
        showWelcome();

        while (gameRunning) {
            showDifficultyMenu();
            DifficultyLevel selectedLevel = getDifficultySelection();

            if (selectedLevel != null) {
                playGame(selectedLevel);
            }
        }

        showGoodbye();
    }

    /**
     * Muestra el mensaje de bienvenida
     */
    private void showWelcome() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║      ¡Bienvenido a MindWords!                ║");
        System.out.println("║    Juego de Puzzle de Palabras Matemáticas    ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Características del juego:");
        System.out.println("- 3 intentos por sesión");
        System.out.println("- 30 segundos por pregunta");
        System.out.println("- 100 puntos por respuesta correcta");
        System.out.println("- Todas las preguntas son sobre cultura matemática");
        System.out.println();
    }

    private void showDifficultyMenu() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║        SELECCIONA TU NIVEL DE DIFICULTAD     ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║ 1. PRINCIPIANTE (4-5 letras)                 ║");
        System.out.println("║ 2. INTERMEDIO (6-7 letras)                   ║");
        System.out.println("║ 3. AVANZADO (7-8 letras)                     ║");
        System.out.println("║ 4. Salir                                      ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    /**
     * Captura la selección del nivel de dificultad del usuario
     * 
     * @return el nivel de dificultad seleccionado, o null si elige salir
     */
    private DifficultyLevel getDifficultySelection() {
        System.out.print("Selecciona una opción (1-4): ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                return DifficultyLevel.PRINCIPIANTE;
            case "2":
                return DifficultyLevel.INTERMEDIO;
            case "3":
                return DifficultyLevel.AVANZADO;
            case "4":
                gameRunning = false;
                return null;
            default:
                System.out.println("Opción no válida. Por favor, intenta de nuevo.");
                System.out.println();
                return getDifficultySelection();
        }
    }

    /**
     * Inicia una partida con el nivel de dificultad seleccionado
     * 
     * @param difficultyLevel el nivel de dificultad seleccionado
     */
    private void playGame(DifficultyLevel difficultyLevel) {
        if (!controller.startNewGame(difficultyLevel)) {
            System.out.println("Error al iniciar el juego. Intenta de nuevo.");
            System.out.println();
            return;
        }

        System.out.println();
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║      ¡Tu sesión de juego ha comenzado!       ║");
        System.out.println("║      Tienes 3 intentos. ¡Buena suerte!       ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();

        while (controller.hasAttemptsRemaining()) {
            playRound();

            if (!controller.hasAttemptsRemaining()) {
                break;
            }
        }

        showGameOver();
    }

    private void playRound() {
        displayQuestion();

        final String[] userAnswer = new String[1];

        System.out.println("Tienes 30 segundos para responder. Escribe tu respuesta:");
        Thread inputThread = new Thread(() -> {
            try {
                // Leer la entrada del usuario
                while (!Thread.currentThread().isInterrupted()) {
                    String input = scanner.nextLine().trim();
                    if (!input.isEmpty()) {
                        userAnswer[0] = input;
                        break;
                    }
                }
            } catch (Exception e) {
            }
        });

        inputThread.setDaemon(true);
        inputThread.start();

        try {
            inputThread.join(30000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (userAnswer[0] != null) {
            if (controller.checkAnswer(userAnswer[0])) {
                System.out.println("\n✅ ¡Correcto! +100 puntos");
                controller.processCorrectAnswer();
            } else {
                System.out.println(
                        "\n❌ Incorrecto. La respuesta correcta era: " + controller.getCurrentCorrectAnswer());
                System.out.println("Pierdes un intento.");
                controller.processFailedAttempt();
            }
        } else {
            System.out.println("\n\n⏱️  ¡Se acabó el tiempo!");
            System.out.println("La respuesta correcta era: " + controller.getCurrentCorrectAnswer());
            System.out.println("Pierdes un intento.");
            controller.processFailedAttempt();
        }

        System.out.println("Puntuación actual: " + controller.getCurrentScore());
        System.out.println("Intentos restantes: " + controller.getAttemptsRemaining());
        System.out.println();
    }

    private void displayQuestion() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║ NIVEL: " + String.format("%-37s║", controller.getCurrentDifficultyLevel()));
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("PISTA: " + controller.getCurrentClue());
        System.out.println("LETRAS: " + controller.getShuffledLetters());
        System.out.println();
    }

    private void showGameOver() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║         ¡FIN DE LA SESIÓN DE JUEGO!          ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║ Puntuación Final: " + String.format("%-25d║", controller.getCurrentScore()));
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    private void showGoodbye() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║      ¡Gracias por jugar MindWords!           ║");
        System.out.println("║       ¡Hasta la próxima vez!                 ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}
