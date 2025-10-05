// src/main/java/org/example/patronesautomovil/Main.java
package org.example.patronesautomovil;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.patronesautomovil.view.MainWindow;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        try {
            MainWindow mainWindow = new MainWindow();
            mainWindow.start(stage);
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error al iniciar la aplicación: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch();
    }
}