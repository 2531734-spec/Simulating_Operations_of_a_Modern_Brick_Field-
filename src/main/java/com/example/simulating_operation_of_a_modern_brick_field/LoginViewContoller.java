package com.example.simulating_operation_of_a_modern_brick_field;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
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

        userTypeCB.getItems().addAll("Purchase Officer", "Material Inspector");

    }
    public boolean isValid() {

        if (userNameTF.getText().isEmpty()) {

            messageLabel.setText("Please enter username");
            return false;

        } else if (passwordTF.getText().isEmpty()) {

            messageLabel.setText("Please enter password");
            return false;

        } else if (userTypeCB.getValue() == null) {

            messageLabel.setText("Please select user type");
            return false;

        }

        return true;
    }

    @javafx.fxml.FXML
    public void loginOnAction(ActionEvent actionEvent) {
        String username = userNameTF.getText();
        String password = passwordTF.getText();
        String userType = userTypeCB.getValue();

        if (isValid()) {

            messageLabel.setText("Login information is valid");

            System.out.println("Username: " + username);
            System.out.println("User Type: " + userType);

        }
    }

}