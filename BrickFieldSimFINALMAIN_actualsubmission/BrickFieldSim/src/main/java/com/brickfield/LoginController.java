package com.brickfield;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField tfUserId;
    @FXML private PasswordField pfPassword;
    @FXML private ComboBox<String> cbRole;

    @FXML
    private void initialize() {
        cbRole.getItems().addAll("Inventory Manager", "Supplier");
        cbRole.setValue("Inventory Manager");
    }

    // No validation: any User ID / Password (even empty) logs in.
    // The role chooses which dashboard and sample data to use.
    @FXML
    private void handleLogin() {
        String id = cbRole.getValue().equals("Supplier") ? "2431989" : "2431417";
        Session.user = DataStore.findUser(id);
        Nav.go("Dashboard.fxml");
    }
}
