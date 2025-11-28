package com.mindwords.controller;

import com.mindwords.model.DifficultyLevel;
import com.mindwords.view.SceneManager;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.util.Duration;

public class GameSceneController {

    @FXML private Label lblScore;
    @FXML private Label lblTime;
    @FXML private Label lblLives;
    @FXML private Label lblLevel;
    @FXML private Label lblClue;
    @FXML private HBox lettersContainer;
    @FXML private HBox answerSlotsContainer;
    @FXML private TextField txtAnswer;

    private GameController gameController;
    private Timeline timeline;

    public GameSceneController() {
        this.gameController = new GameController();
    }

    public void initializeGame(DifficultyLevel level) {
        lblLevel.setText("NIVEL: " + level.name());
        boolean started = gameController.startNewGame(level);
        
        if (started) {
            updateUI();
            startTimer();
        } else {
            // Manejar error de inicio
            System.err.println("No se pudo iniciar el juego");
        }
    }

    private void startTimer() {
        if (timeline != null) {
            timeline.stop();
        }
        
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            gameController.updateTime();
            updateTimerUI();
            
            if (gameController.isTimeUp()) {
                handleTimeUp();
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void updateTimerUI() {
        long remaining = gameController.getTimeRemaining();
        lblTime.setText(remaining + "s");
        
        // Alerta visual si queda poco tiempo
        if (remaining <= 5) {
            lblTime.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 24px; -fx-font-weight: bold;");
        } else {
            lblTime.setStyle("-fx-text-fill: #1a2b49; -fx-font-size: 24px; -fx-font-weight: bold;");
        }
    }

    private void updateUI() {
        lblScore.setText(String.valueOf(gameController.getCurrentScore()));
        lblLives.setText(String.valueOf(gameController.getAttemptsRemaining()));
        lblClue.setText(gameController.getCurrentClue());
        
        // Actualizar letras desordenadas
        lettersContainer.getChildren().clear();
        String shuffled = gameController.getShuffledLetters();
        if (shuffled != null) {
            for (char c : shuffled.toCharArray()) {
                Label letterTile = new Label(String.valueOf(c));
                letterTile.getStyleClass().add("letter-tile");
                lettersContainer.getChildren().add(letterTile);
            }
        }

        // Actualizar slots de respuesta (visual)
        answerSlotsContainer.getChildren().clear();
        if (shuffled != null) {
             for (int i = 0; i < shuffled.length(); i++) {
                Label slot = new Label();
                slot.getStyleClass().add("answer-slot");
                answerSlotsContainer.getChildren().add(slot);
            }
        }
        
        txtAnswer.clear();
        txtAnswer.requestFocus();
    }

    @FXML
    private void onAnswerSubmit(ActionEvent event) {
        String answer = txtAnswer.getText().trim();
        if (answer.isEmpty()) return;

        boolean correct = gameController.checkAnswer(answer);
        
        if (correct) {
            System.out.println("¡Correcto!");
            gameController.processCorrectAnswer();
            // Reiniciar timer para la siguiente palabra si es necesario, 
            // o dejar que siga si el juego es continuo. Asumimos reinicio por palabra según reglas.
            // Pero GameController maneja el tiempo global o por palabra? 
            // Revisando GameController, updateTime incrementa un contador. 
            // Asumiremos que el tiempo es por palabra según la regla "Cada palabra tiene 30 segundos".
            // Necesitamos resetear el timer visual si la lógica lo requiere.
            // GameService.handleCorrectAnswer debería resetear el tiempo en el modelo.
            updateUI();
        } else {
            System.out.println("Incorrecto");
            // Feedback visual de error
            gameController.processFailedAttempt(); // Esto resta vida
            updateUI();
            
            if (!gameController.hasAttemptsRemaining()) {
                gameOver();
            }
        }
    }

    private void handleTimeUp() {
        System.out.println("Tiempo agotado");
        gameController.processFailedAttempt();
        updateUI();
        
        if (!gameController.hasAttemptsRemaining()) {
            gameOver();
        } else {
             // Si hay vidas, pasar a siguiente palabra o reiniciar tiempo?
             // La regla dice "Pierdes 1 vida si fallas o se acaba el tiempo".
             // Asumimos que pasa a la siguiente palabra o reinicia la misma.
             // GameService.handleFailedAttempt debería manejar esto.
        }
    }

    private void gameOver() {
        if (timeline != null) timeline.stop();
        System.out.println("Game Over");
        // Mostrar alerta o volver al menú
        // Por ahora volvemos al menú
        onChangeLevelClicked(null);
    }

    @FXML
    private void onChangeLevelClicked(ActionEvent event) {
        if (timeline != null) timeline.stop();
        SceneManager.getInstance().switchScene("/com/mindwords/fxml/MainMenu.fxml");
    }
}
