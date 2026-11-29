package com.example.simulating_operation_of_a_modern_brick_field;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class SupplierInvoiceViewController
{
    @javafx.fxml.FXML
    private DatePicker invoiceDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodCB;
    @javafx.fxml.FXML
    private TextField invoiceIdTF;
    @javafx.fxml.FXML
    private TextField totalAmountTF;

    @javafx.fxml.FXML
    public void initialize() {
        paymentMethodCB.getItems().addAll(
                "Cash",
                "Bank Transfer",
                "Cheque"
        );
    }

    @javafx.fxml.FXML
    public void backOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void recordPaymentOA(ActionEvent actionEvent) {
    }
}