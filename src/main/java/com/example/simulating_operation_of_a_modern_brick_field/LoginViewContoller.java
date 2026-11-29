package com.example.simulating_operation_of_a_modern_brick_field;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LoginViewContoller
{
    @javafx.fxml.FXML
    private TextField userNameTF;
    @javafx.fxml.FXML
    private TextField passwordTF;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private ComboBox<String> userTypeCB;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void loginOnAction(ActionEvent actionEvent) {
        String username = userNameTF.getText();
        String password = passwordTF.getText();

        System.out.println("Username:" + username);
        System.out.println("Password:" + password);
    }
}