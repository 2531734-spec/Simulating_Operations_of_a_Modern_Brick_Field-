package com.example.simulating_operations_of_a_modern_brick_field.controller;

import com.example.simulating_operations_of_a_modern_brick_field.model.SecurityRecord;
import com.example.simulating_operations_of_a_modern_brick_field.service.SecurityService;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class SecurityController {

    @FXML private TextField subjectField;
    @FXML private TextField detailsField;

    @FXML private TableView<SecurityRecord> securityTable;
    @FXML private TableColumn<SecurityRecord, String> goalColumn;
    @FXML private TableColumn<SecurityRecord, String> subjectColumn;
    @FXML private TableColumn<SecurityRecord, String> detailsColumn;
    @FXML private TableColumn<SecurityRecord, String> statusColumn;

    @FXML private Label messageLabel;

    private final SecurityService service = new SecurityService();

    @FXML
    public void initialize() {
        goalColumn.setCellValueFactory(
                new PropertyValueFactory<>("goal"));

        subjectColumn.setCellValueFactory(
                new PropertyValueFactory<>("subject"));

        detailsColumn.setCellValueFactory(
                new PropertyValueFactory<>("details"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        refreshTable();
        messageLabel.setText("Security Officer Panel is ready.");
    }

    private boolean checkInput() {
        if (subjectField.getText() == null
                || subjectField.getText().trim().isEmpty()
                || detailsField.getText() == null
                || detailsField.getText().trim().isEmpty()) {

            messageLabel.setText("Please enter both Subject and Details.");
            return false;
        }

        return true;
    }

    private void refreshTable() {
        securityTable.setItems(
                FXCollections.observableArrayList(service.viewReports())
        );
    }

    private String getSubject() {
        return subjectField.getText().trim();
    }

    private String getDetails() {
        return detailsField.getText().trim();
    }

    private void clearFields() {
        subjectField.clear();
        detailsField.clear();
    }

    // Goal 1: Record personnel entry and exit
    @FXML
    private void personnelEntryExit() {
        if (!checkInput()) return;

        messageLabel.setText(
                service.personnelEntryExit(getSubject(), getDetails())
        );

        refreshTable();
        clearFields();
    }

    // Goal 2: Record vehicle entry and exit
    @FXML
    private void vehicleEntryExit() {
        if (!checkInput()) return;

        messageLabel.setText(
                service.vehicleEntryExit(getSubject(), getDetails())
        );

        refreshTable();
        clearFields();
    }

    // Goal 3: Verify visitor
    @FXML
    private void verifyVisitor() {
        if (!checkInput()) return;

        messageLabel.setText(
                service.verifyVisitor(getSubject(), getDetails())
        );

        refreshTable();
        clearFields();
    }

    // Goal 4: Verify delivery vehicle information
    @FXML
    private void verifyDeliveryVehicle() {
        if (!checkInput()) return;

        messageLabel.setText(
                service.verifyDeliveryVehicle(getSubject(), getDetails())
        );

        refreshTable();
        clearFields();
    }

    // Goal 5: Monitor restricted areas
    @FXML
    private void monitorRestrictedArea() {
        if (!checkInput()) return;

        messageLabel.setText(
                service.monitorRestrictedArea(getSubject(), getDetails())
        );

        refreshTable();
        clearFields();
    }

    // Goal 6: Record security incidents
    @FXML
    private void recordIncident() {
        if (!checkInput()) return;

        messageLabel.setText(
                service.recordIncident(getSubject(), getDetails())
        );

        refreshTable();
        clearFields();
    }

    // Goal 7: Record emergency site access
    @FXML
    private void emergencyAccess() {
        if (!checkInput()) return;

        messageLabel.setText(
                service.emergencyAccess(getSubject(), getDetails())
        );

        refreshTable();
        clearFields();
    }

    // Goal 8: View security reports
    @FXML
    private void showReports() {
        refreshTable();
        messageLabel.setText("Security reports loaded.");
    }
}
