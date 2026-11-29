
package com.example.simulating_operations_of_a_modern_brick_field.mahin.controller;

import com.example.simulating_operations_of_a_modern_brick_field.mahin.model.ManagementReport;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.ArrayList;

public class ManagementReportController {

    @FXML
    private TextField reportIdField;

    @FXML
    private TextField reportTitleField;

    @FXML
    private DatePicker startDatePicker;

    @FXML
    private DatePicker endDatePicker;

    @FXML
    private CheckBox laborCheckBox;

    @FXML
    private CheckBox productionCheckBox;

    @FXML
    private CheckBox inventoryCheckBox;

    @FXML
    private CheckBox purchaseCheckBox;

    @FXML
    private CheckBox supplyCheckBox;

    @FXML
    private CheckBox salesCheckBox;

    @FXML
    private CheckBox feedbackCheckBox;

    public static ArrayList<ManagementReport> managementReports = new ArrayList<>();

    @FXML
    private void generateManagementReport() {

        String reportId = reportIdField.getText();
        String reportTitle = reportTitleField.getText();

        LocalDate startDate = startDatePicker.getValue();
        LocalDate endDate = endDatePicker.getValue();

        if (reportId.isEmpty() || reportTitle.isEmpty()
                || startDate == null || endDate == null) {

            showAlert("Please fill in all required fields.");
            return;
        }

        if (endDate.isBefore(startDate)) {
            showAlert("End date cannot be before start date.");
            return;
        }

        String departments = "";

        if (laborCheckBox.isSelected()) {
            departments += "Labor, ";
        }

        if (productionCheckBox.isSelected()) {
            departments += "Production, ";
        }

        if (inventoryCheckBox.isSelected()) {
            departments += "Inventory, ";
        }

        if (purchaseCheckBox.isSelected()) {
            departments += "Purchase and Materials, ";
        }

        if (supplyCheckBox.isSelected()) {
            departments += "Supply, ";
        }

        if (salesCheckBox.isSelected()) {
            departments += "Sales, ";
        }

        if (feedbackCheckBox.isSelected()) {
            departments += "Client Feedback, ";
        }

        if (departments.isEmpty()) {
            showAlert("Please select at least one department.");
            return;
        }

        departments = departments.substring(0, departments.length() - 2);

        String summary = "Management Report: " + reportTitle
                + "\nReporting Period: " + startDate + " to " + endDate
                + "\nDepartments Included: " + departments;

        ManagementReport report = new ManagementReport(
                reportId,
                startDate,
                endDate,
                LocalDate.now(),
                departments,
                summary
        );

        managementReports.add(report);

        showAlert("Management report generated successfully!");

        reportIdField.clear();
        reportTitleField.clear();
        startDatePicker.setValue(null);
        endDatePicker.setValue(null);

        laborCheckBox.setSelected(false);
        productionCheckBox.setSelected(false);
        inventoryCheckBox.setSelected(false);
        purchaseCheckBox.setSelected(false);
        supplyCheckBox.setSelected(false);
        salesCheckBox.setSelected(false);
        feedbackCheckBox.setSelected(false);
    }

    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Management Report");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
