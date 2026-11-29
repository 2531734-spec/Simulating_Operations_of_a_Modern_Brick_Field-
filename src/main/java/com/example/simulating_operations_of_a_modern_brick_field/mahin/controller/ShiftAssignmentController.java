
package com.example.simulating_operations_of_a_modern_brick_field.mahin.controller;

import com.example.simulating_operations_of_a_modern_brick_field.mahin.model.ShiftAssignment;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class ShiftAssignmentController {

    @FXML
    private TextField assignmentIdField;

    @FXML
    private TextField workerIdField;

    @FXML
    private DatePicker shiftDatePicker;

    @FXML
    private TextField startTimeField;

    @FXML
    private TextField endTimeField;

    public static ArrayList<ShiftAssignment> shiftAssignments = new ArrayList<>();

    @FXML
    private void createShiftAssignment() {

        String assignmentId = assignmentIdField.getText();
        String workerId = workerIdField.getText();
        LocalDate shiftDate = shiftDatePicker.getValue();

        if (assignmentId.isEmpty() || workerId.isEmpty()
                || shiftDate == null || startTimeField.getText().isEmpty()
                || endTimeField.getText().isEmpty()) {

            showAlert("Please fill in all fields.");
            return;
        }

        try {

            LocalTime startTime = LocalTime.parse(startTimeField.getText());
            LocalTime endTime = LocalTime.parse(endTimeField.getText());

            if (!endTime.isAfter(startTime)) {
                showAlert("End time must be after start time.");
                return;
            }

            ShiftAssignment assignment = new ShiftAssignment(
                    assignmentId,
                    workerId,
                    shiftDate,
                    startTime,
                    endTime
            );

            shiftAssignments.add(assignment);

            showAlert("Shift assignment created successfully!");

            assignmentIdField.clear();
            workerIdField.clear();
            shiftDatePicker.setValue(null);
            startTimeField.clear();
            endTimeField.clear();

        } catch (DateTimeParseException e) {
            showAlert("Enter time in HH:mm format, such as 08:00.");
        }
    }

    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Shift Assignment");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
