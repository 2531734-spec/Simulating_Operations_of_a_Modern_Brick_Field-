package com.example.simulating_operations_of_a_modern_brick_field.controller;

import com.example.simulating_operations_of_a_modern_brick_field.model.User;
import com.example.simulating_operations_of_a_modern_brick_field.service.AuthService;
import com.example.simulating_operations_of_a_modern_brick_field.HelloApplication;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin() {

        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter username and password.");
            return;
        }

        User user = authService.login(username, password);

        if (user == null) {
            messageLabel.setText("Invalid username or password.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    HelloApplication.class.getResource("dashboard.fxml")
            );

            Parent root = loader.load();

            DashboardController controller = loader.getController();
            controller.setUser(user);

            Stage stage = (Stage) usernameField.getScene().getWindow();

            stage.setScene(new Scene(root, 700, 500));
            stage.setTitle("Modern Brick Field - Dashboard");

        } catch (IOException e) {
            e.printStackTrace();
            messageLabel.setText("Dashboard could not be opened.");
        }
    }
}
