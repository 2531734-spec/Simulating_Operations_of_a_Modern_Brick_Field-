
package com.example.simulating_operation_of_a_modern_brick_field;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class MaterialInspectionReportViewController
{
    @javafx.fxml.FXML
    private TextField reportIdTF;

    @javafx.fxml.FXML
    private DatePicker reportDateDP;

    @javafx.fxml.FXML
    private ComboBox<String> reportTypeCB;

    @javafx.fxml.FXML
    public void initialize() {
        reportTypeCB.getItems().addAll(
                "Inspection",
                "Quality",
                "Rejection"
        );
    }

    @javafx.fxml.FXML
    public void backOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void generateReportOA(ActionEvent actionEvent) {
    }
}
