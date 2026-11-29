package com.brickfield;

import javafx.application.Application;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        Nav.setStage(stage);
        stage.setTitle("Modern Brick Field Simulation");
        Nav.go("Login.fxml");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
