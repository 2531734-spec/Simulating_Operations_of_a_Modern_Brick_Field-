package com.example.simulating_operation_of_a_modern_brick_field;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class DeliveryRecordViewController
{
    @javafx.fxml.FXML
    private TextField deliveryIdTF;
    @javafx.fxml.FXML
    private DatePicker deliveryDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> deliveryStatusCB;
    @javafx.fxml.FXML
    private TextField deliveredQuantityTF;

    @javafx.fxml.FXML
    public void initialize() {
        deliveryStatusCB.getItems().addAll(
                "Pending",
                "Delivered"
        );
    }}