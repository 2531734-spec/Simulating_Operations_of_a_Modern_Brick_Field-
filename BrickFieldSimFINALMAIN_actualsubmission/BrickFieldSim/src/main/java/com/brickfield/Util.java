package com.brickfield;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

// Small helper methods used by all controllers.
public class Util {

    public static void info(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).showAndWait();
    }

    public static void error(String msg) {
        new Alert(Alert.AlertType.ERROR, msg).showAndWait();
    }

    public static boolean confirm(String msg) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, msg, ButtonType.YES, ButtonType.NO);
        return a.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    public static boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    // Returns the whole number, or null if the text is not a whole number.
    public static Integer toWhole(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return null;
        }
    }

    // Returns the number, or null if the text is not a number.
    public static Double toNumber(String s) {
        try {
            double d = Double.parseDouble(s.trim());
            return (Double.isNaN(d) || Double.isInfinite(d)) ? null : d;
        } catch (Exception e) {
            return null;
        }
    }
}
