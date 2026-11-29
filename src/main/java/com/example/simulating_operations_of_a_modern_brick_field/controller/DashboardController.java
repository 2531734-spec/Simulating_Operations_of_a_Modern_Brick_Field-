package com.example.simulating_operations_of_a_modern_brick_field.controller;

import com.example.simulating_operations_of_a_modern_brick_field.HelloApplication;
import com.example.simulating_operations_of_a_modern_brick_field.model.User;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class DashboardController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private VBox deliveryMenu;

    @FXML
    private VBox securityMenu;

    private User currentUser;

    public void setUser(User user) {

        currentUser = user;

        welcomeLabel.setText("Welcome, " + user.getName());
        roleLabel.setText("Role: " + user.getRole());

        deliveryMenu.setVisible(false);
        deliveryMenu.setManaged(false);

        securityMenu.setVisible(false);
        securityMenu.setManaged(false);

        if (user.getRole().equals("DELIVERY_MAN")) {
            deliveryMenu.setVisible(true);
            deliveryMenu.setManaged(true);
        } else if (user.getRole().equals("SECURITY_OFFICER")) {
            securityMenu.setVisible(true);
            securityMenu.setManaged(true);
        }
    }

    @FXML
    public void openDeliverySchedule() {

        if (currentUser == null ||
                !currentUser.getRole().equals("DELIVERY_MAN")) {
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    HelloApplication.class.getResource("delivery-schedule.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) welcomeLabel.getScene().getWindow();

            stage.setScene(new Scene(root, 750, 500));
            stage.setTitle("Assigned Delivery Schedule");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openSecurityPanel() {

        if (currentUser == null ||
                !currentUser.getRole().equals("SECURITY_OFFICER")) {
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    HelloApplication.class.getResource("security.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(new Scene(root, 750, 650));
            stage.setTitle("Security Officer Panel");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
