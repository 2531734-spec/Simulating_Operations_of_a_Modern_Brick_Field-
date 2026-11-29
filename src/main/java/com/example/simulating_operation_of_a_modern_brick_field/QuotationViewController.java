package com.example.simulating_operation_of_a_modern_brick_field;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class QuotationViewController
{
    @javafx.fxml.FXML
    private TextField priceTF;
    @javafx.fxml.FXML
    private TextField quantityTF;
    @javafx.fxml.FXML
    private DatePicker validityDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> supplierCB;

    @javafx.fxml.FXML
    public void initialize() {

        supplierCB.getItems().addAll(
                "ABC Suppliers",
                "XYZ Suppliers",
                "Modern Brick Materials"
        );
    }

    @javafx.fxml.FXML
    public void selectQuotationOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backOA(ActionEvent actionEvent) {

    }

}