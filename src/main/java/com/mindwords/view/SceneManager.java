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
        switchScene(fxmlPath, null);
    }

    /**
     * Cambia la escena actual y permite configurar el controlador.
     * @param fxmlPath Ruta relativa al archivo FXML
     * @param controllerSetup Consumer para configurar el controlador (puede ser null)
     * @param <T> Tipo del controlador
     */
    public <T> void switchScene(String fxmlPath, java.util.function.Consumer<T> controllerSetup) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            if (controllerSetup != null) {
                T controller = loader.getController();
                controllerSetup.accept(controller);
            }

            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al cargar la escena: " + fxmlPath);
        }
    }
}
