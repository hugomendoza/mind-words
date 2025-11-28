package com.mindwords.controller;

import com.mindwords.model.DifficultyLevel;
import com.mindwords.view.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainMenuController {

    @FXML
    private Button btnBeginner;

    @FXML
    private Button btnIntermediate;

    @FXML
    private Button btnAdvanced;

    @FXML
    public void initialize() {
        // Inicialización si es necesaria
    }

    @FXML
    private void onBeginnerClicked() {
        System.out.println("Nivel Principiante seleccionado");
        startGame(DifficultyLevel.PRINCIPIANTE);
    }

    @FXML
    private void onIntermediateClicked() {
        System.out.println("Nivel Intermedio seleccionado");
        startGame(DifficultyLevel.INTERMEDIO);
    }

    @FXML
    private void onAdvancedClicked() {
        System.out.println("Nivel Avanzado seleccionado");
        startGame(DifficultyLevel.AVANZADO);
    }

    private void startGame(DifficultyLevel level) {
        SceneManager.getInstance().switchScene("/com/mindwords/fxml/GameScene.fxml", 
            (GameSceneController controller) -> controller.initializeGame(level)
        );
    }
}
