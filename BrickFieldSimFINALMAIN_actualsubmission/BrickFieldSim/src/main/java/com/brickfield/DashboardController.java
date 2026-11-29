package com.brickfield;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class DashboardController {

    @FXML private Label lblWelcome;
    @FXML private Label lblRole;
    @FXML private VBox invMenu;
    @FXML private VBox supMenu;

    @FXML
    private void initialize() {
        User u = Session.user;
        lblWelcome.setText("Welcome, " + u.getName());
        lblRole.setText("Role: " + u.getRole());

        // show only the menu that belongs to the logged-in role
        boolean isInventory = u.getRole().equals("Inventory Manager");
        invMenu.setVisible(isInventory);
        invMenu.setManaged(isInventory);
        supMenu.setVisible(!isInventory);
        supMenu.setManaged(!isInventory);
    }

    // Every menu button stores the FXML file name in its userData.
    @FXML
    private void openScreen(javafx.event.ActionEvent event) {
        Node source = (Node) event.getSource();
        Nav.go((String) source.getUserData());
    }

    @FXML
    private void handleSignOut() {
        if (Util.confirm("Are you sure you want to sign out?")) {
            Session.user = null;
            Nav.go("Login.fxml");
        }
    }
}
