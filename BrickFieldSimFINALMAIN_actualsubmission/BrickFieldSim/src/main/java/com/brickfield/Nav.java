package com.brickfield;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Switches between screens (FXML files).
public class Nav {

    private static Stage stage;

    public static void setStage(Stage s) {
        stage = s;
    }

    public static void go(String fxmlName) {
        try {
            FXMLLoader loader = new FXMLLoader(Nav.class.getResource(fxmlName));
            stage.setScene(new Scene(loader.load()));
        } catch (Exception e) {
            e.printStackTrace();
            Util.error("Cannot open screen: " + fxmlName);
        }
    }
}
