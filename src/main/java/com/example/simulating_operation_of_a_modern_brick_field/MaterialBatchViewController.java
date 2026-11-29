package com.example.simulating_operation_of_a_modern_brick_field;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class MaterialBatchViewController
{
    @javafx.fxml.FXML
    private TextField batchIdTF;
    @javafx.fxml.FXML
    private TextField materialTypeTF;
    @javafx.fxml.FXML
    private ComboBox<String> batchStatusCB;
    @javafx.fxml.FXML
    private TextField receivedQuantityTF;

    @javafx.fxml.FXML
    public void initialize() {
        batchStatusCB.getItems().addAll(
                "Accepted",
                "Rejected"
        );
    }

    @javafx.fxml.FXML
    public void backOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void updateBatchStatusOA(ActionEvent actionEvent) {
    }
}