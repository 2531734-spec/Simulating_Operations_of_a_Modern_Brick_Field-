
package com.example.simulating_operations_of_a_modern_brick_field.controller;

import com.example.simulating_operations_of_a_modern_brick_field.model.DeliveryRecord;
import com.example.simulating_operations_of_a_modern_brick_field.service.DeliveryService;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class DeliveryScheduleController {

    @FXML private TableView<DeliveryRecord> deliveryTable;
    @FXML private TableColumn<DeliveryRecord, String> orderColumn;
    @FXML private TableColumn<DeliveryRecord, String> customerColumn;
    @FXML private TableColumn<DeliveryRecord, String> addressColumn;
    @FXML private TableColumn<DeliveryRecord, String> dateColumn;
    @FXML private TableColumn<DeliveryRecord, String> statusColumn;

    @FXML private TextField vehicleField;
    @FXML private TextField documentField;
    @FXML private TextField requiredField;
    @FXML private TextField loadedField;
    @FXML private TextField progressField;
    @FXML private TextField dispatchedField;
    @FXML private TextField deliveredField;
    @FXML private TextField reasonField;
    @FXML private TextField returnedField;

    @FXML private Label messageLabel;

    private final DeliveryService service = new DeliveryService();

    // Current sample Delivery Man ID
    private final String deliveryManId = "5";

    @FXML
    public void initialize() {

        orderColumn.setCellValueFactory(
                new PropertyValueFactory<>("orderNumber"));

        customerColumn.setCellValueFactory(
                new PropertyValueFactory<>("customerName"));

        addressColumn.setCellValueFactory(
                new PropertyValueFactory<>("deliveryAddress"));

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("deliveryDate"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("deliveryStatus"));

        showSchedule();
    }

    // Goal 1: View Assigned Delivery Schedule
    @FXML
    private void showSchedule() {

        deliveryTable.setItems(
                FXCollections.observableArrayList(
                        service.viewAssignedSchedule(deliveryManId)
                )
        );

        messageLabel.setText("Assigned delivery schedule loaded.");
    }

    // Goal 2: Confirm Delivery Vehicle Readiness
    @FXML
    private void vehicleReadiness() {

        String status = vehicleField.getText().trim();

        if (status.isEmpty()) {
            messageLabel.setText("Enter vehicle readiness status.");
            return;
        }

        if (!status.equalsIgnoreCase("Ready")
                && !status.equalsIgnoreCase("Not Ready")) {

            messageLabel.setText("Enter Ready or Not Ready.");
            return;
        }

        messageLabel.setText(
                service.confirmVehicleReadiness(status)
        );
    }

    // Goal 3: Receive Dispatch Documents for Delivery
    @FXML
    private void dispatchDocuments() {

        String status = documentField.getText().trim();

        if (status.isEmpty()) {
            messageLabel.setText("Enter dispatch document status.");
            return;
        }

        if (status.equalsIgnoreCase("Available")) {

            messageLabel.setText(
                    service.confirmDispatchDocuments(true)
            );

        } else if (status.equalsIgnoreCase("Missing")) {

            messageLabel.setText(
                    service.confirmDispatchDocuments(false)
            );

        } else {

            messageLabel.setText("Enter Available or Missing.");
        }
    }

    // Goal 4: Load Bricks for Assigned Delivery
    @FXML
    private void brickLoading() {

        try {

            int required = Integer.parseInt(
                    requiredField.getText().trim()
            );

            int loaded = Integer.parseInt(
                    loadedField.getText().trim()
            );

            if (required <= 0 || loaded < 0) {
                messageLabel.setText(
                        "Enter valid positive required quantity and non-negative loaded quantity."
                );
                return;
            }

            messageLabel.setText(
                    service.confirmBrickLoading(required, loaded)
            );

            showSchedule();

        } catch (NumberFormatException e) {

            messageLabel.setText(
                    "Enter valid numeric quantities."
            );
        }
    }

    // Goal 5: Update Delivery Departure Status
    @FXML
    private void deliveryProgress() {

        String progress = progressField.getText().trim();

        if (progress.isEmpty()) {
            messageLabel.setText("Enter delivery departure status.");
            return;
        }

        if (!progress.equalsIgnoreCase("Departed")
                && !progress.equalsIgnoreCase("Not Departed")
                && !progress.equalsIgnoreCase("Delayed")) {

            messageLabel.setText(
                    "Enter Departed, Not Departed or Delayed."
            );
            return;
        }

        messageLabel.setText(
                service.updateDeliveryProgress(progress)
        );

        showSchedule();
    }

    // Goal 6: Confirm Delivery at Customer Location
    @FXML
    private void customerDelivery() {

        try {

            int dispatched = Integer.parseInt(
                    dispatchedField.getText().trim()
            );

            int delivered = Integer.parseInt(
                    deliveredField.getText().trim()
            );

            if (dispatched <= 0 || delivered < 0
                    || delivered > dispatched) {

                messageLabel.setText(
                        "Enter valid dispatched and delivered quantities."
                );
                return;
            }

            messageLabel.setText(
                    service.confirmCustomerDelivery(
                            dispatched, delivered
                    )
            );

            showSchedule();

        } catch (NumberFormatException e) {

            messageLabel.setText(
                    "Enter valid numeric quantities."
            );
        }
    }

    // Goal 7: Record Delivery Exceptions and Returned Bricks
    @FXML
    private void deliveryException() {

        String reason = reasonField.getText().trim();

        if (reason.isEmpty()) {
            messageLabel.setText("Enter delivery exception reason.");
            return;
        }

        try {

            int returned = Integer.parseInt(
                    returnedField.getText().trim()
            );

            if (returned < 0) {
                messageLabel.setText(
                        "Returned quantity cannot be negative."
                );
                return;
            }

            messageLabel.setText(
                    service.recordDeliveryException(reason, returned)
            );

            showSchedule();

        } catch (NumberFormatException e) {

            messageLabel.setText(
                    "Enter a valid returned quantity."
            );
        }
    }

    // Goal 8: View Delivery History
    @FXML
    private void deliveryHistory() {

        ArrayList<DeliveryRecord> assignedHistory =
                new ArrayList<>();

        for (DeliveryRecord record : service.viewDeliveryHistory()) {

            if (deliveryManId.equals(record.getDeliveryManId())) {
                assignedHistory.add(record);
            }
        }

        deliveryTable.setItems(
                FXCollections.observableArrayList(assignedHistory)
        );

        messageLabel.setText("Assigned delivery history loaded.");
    }
}
