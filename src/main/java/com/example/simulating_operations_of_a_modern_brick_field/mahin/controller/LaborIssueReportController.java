
package com.example.simulating_operations_of_a_modern_brick_field.mahin.controller;

import com.example.simulating_operations_of_a_modern_brick_field.mahin.model.LaborIssueReport;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.ArrayList;

public class LaborIssueReportController {

    @FXML
    private TextField reportIdField;

    @FXML
    private ComboBox<String> issueTypeComboBox;

    @FXML
    private TextField workAreaField;

    @FXML
    private TextField workersAffectedField;

    @FXML
    private DatePicker reportDatePicker;

    @FXML
    private TextArea descriptionArea;

    @FXML
    private ComboBox<String> statusComboBox;

    public static ArrayList<LaborIssueReport> laborIssueReports = new ArrayList<>();

    @FXML
    public void initialize() {

        issueTypeComboBox.getItems().addAll(
                "Labor Shortage",
                "Absenteeism",
                "Worker-related Issue"
        );

        statusComboBox.getItems().addAll(
                "Pending",
                "Under Review",
                "Resolved"
        );

        statusComboBox.setValue("Pending");
    }

    @FXML
    private void submitReport() {

        String reportId = reportIdField.getText();
        String issueType = issueTypeComboBox.getValue();
        String workArea = workAreaField.getText();
        String workersText = workersAffectedField.getText();
        LocalDate reportDate = reportDatePicker.getValue();
        String description = descriptionArea.getText();
        String status = statusComboBox.getValue();

        if (reportId.isEmpty() || issueType == null
                || workArea.isEmpty() || workersText.isEmpty()
                || reportDate == null || description.isEmpty()
                || status == null) {

            showAlert("Please fill in all fields.");
            return;
        }

        try {

            int workersAffected = Integer.parseInt(workersText);

            if (workersAffected <= 0) {
                showAlert("Number of workers affected must be greater than zero.");
                return;
            }

            LaborIssueReport report = new LaborIssueReport(
                    reportId,
                    issueType,
                    workArea,
                    workersAffected,
                    reportDate,
                    description,
                    status
            );

            laborIssueReports.add(report);

            showAlert("Labor issue report submitted successfully!");

            reportIdField.clear();
            issueTypeComboBox.setValue(null);
            workAreaField.clear();
            workersAffectedField.clear();
            reportDatePicker.setValue(null);
            descriptionArea.clear();
            statusComboBox.setValue("Pending");

        } catch (NumberFormatException e) {
            showAlert("Please enter a valid whole number.");
        }
    }

    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Labor Issue Report");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
