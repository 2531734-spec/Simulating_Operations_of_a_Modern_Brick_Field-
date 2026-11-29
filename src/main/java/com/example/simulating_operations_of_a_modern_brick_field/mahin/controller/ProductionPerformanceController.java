
package com.example.simulating_operations_of_a_modern_brick_field.mahin.controller;

import com.example.simulating_operations_of_a_modern_brick_field.mahin.model.ProductionPerformance;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.time.LocalDate;
import java.util.ArrayList;

public class ProductionPerformanceController {

    @FXML
    private DatePicker startDatePicker;

    @FXML
    private DatePicker endDatePicker;

    @FXML
    private ComboBox<String> productionLineComboBox;

    @FXML
    private Label plannedBricksLabel;

    @FXML
    private Label actualBricksLabel;

    @FXML
    private Label defectiveBricksLabel;

    @FXML
    private TextArea summaryArea;

    public static ArrayList<ProductionPerformance> productionRecords = new ArrayList<>();

    @FXML
    public void initialize() {
        productionLineComboBox.getItems().add("All Lines");
        productionLineComboBox.setValue("All Lines");
    }

    @FXML
    private void viewPerformance() {

        LocalDate startDate = startDatePicker.getValue();
        LocalDate endDate = endDatePicker.getValue();

        if (startDate == null || endDate == null) {
            showAlert("Please select both dates.");
            return;
        }

        if (endDate.isBefore(startDate)) {
            showAlert("End date cannot be before start date.");
            return;
        }

        int totalPlanned = 0;
        int totalProduced = 0;
        int totalDefective = 0;

        for (ProductionPerformance record : productionRecords) {

            LocalDate date = record.getProductionDate();

            if (!date.isBefore(startDate) && !date.isAfter(endDate)) {

                totalPlanned += record.getPlannedBricks();
                totalProduced += record.getBricksProduced();
                totalDefective += record.getDefectiveBricks();
            }
        }

        plannedBricksLabel.setText(String.valueOf(totalPlanned));
        actualBricksLabel.setText(String.valueOf(totalProduced));
        defectiveBricksLabel.setText(String.valueOf(totalDefective));

        if (totalPlanned > 0) {

            double achievement = (totalProduced * 100.0) / totalPlanned;

            summaryArea.setText(
                    "Production Achievement: "
                            + String.format("%.2f", achievement) + "%"
                            + "\nProduction Difference: "
                            + (totalProduced - totalPlanned) + " bricks"
            );

        } else {
            summaryArea.setText("No production records found for this period.");
        }
    }

    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Production Performance");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
