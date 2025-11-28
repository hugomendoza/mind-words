package com.mindwords;

import com.mindwords.view.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * <strong>Main</strong>
 * 
 * <p>
 * Clase principal que inicia la aplicación MindWords con JavaFX.
 * </p>
 */
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("MindWords - Cultura Matemática");
        
        // Configurar SceneManager
        SceneManager.getInstance().setPrimaryStage(primaryStage);
        
        // Cargar Menú Principal
        SceneManager.getInstance().switchScene("/com/mindwords/fxml/MainMenu.fxml");
    }

    /**
     * Método principal que inicia la aplicación
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        launch(args);
    }
}
