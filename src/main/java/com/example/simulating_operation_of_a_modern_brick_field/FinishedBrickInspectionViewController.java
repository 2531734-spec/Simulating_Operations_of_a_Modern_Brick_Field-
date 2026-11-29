package com.example.simulating_operation_of_a_modern_brick_field;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class FinishedBrickInspectionViewController
{
    @javafx.fxml.FXML
    private TextField inspectionIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> brickGradeCB;
    @javafx.fxml.FXML
    private TextField sampleSizeTF;
    @javafx.fxml.FXML
    private TextField defectCountTF;

    @javafx.fxml.FXML
    public void initialize() {
        brickGradeCB.getItems().addAll(
                "Grade A",
                "Grade B",
                "Grade C"
        );

    }

    @javafx.fxml.FXML
    public void calculateDefectPercentageOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void assignGradeOA(ActionEvent actionEvent) {
    }
}