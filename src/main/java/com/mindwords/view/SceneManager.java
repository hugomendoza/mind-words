package com.mindwords.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Objects;

/**
 * Gestor de escenas para la navegación en la aplicación.
 */
public class SceneManager {
    private static SceneManager instance;
    private Stage primaryStage;

    private SceneManager() {}

    public static SceneManager getInstance() {
        if (instance == null) {
            instance = new SceneManager();
        }
        return instance;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    /**
     * Cambia la escena actual a la especificada por el archivo FXML.
     * @param fxmlPath Ruta relativa al archivo FXML (ej: "/com/mindwords/fxml/MainMenu.fxml")
     */
    public void switchScene(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlPath)));
            Scene scene = new Scene(root);
            
            // Aplicar estilos globales si es necesario, aunque ya están en el FXML
            // scene.getStylesheets().add(getClass().getResource("/com/mindwords/css/styles.css").toExternalForm());

            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al cargar la escena: " + fxmlPath);
        }
    }
}
