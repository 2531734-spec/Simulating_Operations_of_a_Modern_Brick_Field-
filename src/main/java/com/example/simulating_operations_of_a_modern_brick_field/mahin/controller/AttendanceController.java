
package com.example.simulating_operations_of_a_modern_brick_field.mahin.controller;

import com.example.simulating_operations_of_a_modern_brick_field.mahin.model.AttendanceRecord;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class AttendanceController {

    @FXML
    private TextField attendanceIdField;

    @FXML
    private TextField workerIdField;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TextField checkInTimeField;

    @FXML
    private TextField checkOutTimeField;

    @FXML
    private ComboBox<String> statusComboBox;

    public static ArrayList<AttendanceRecord> attendanceRecords = new ArrayList<>();

    @FXML
    public void initialize() {

        statusComboBox.getItems().addAll(
                "Present",
                "Absent",
                "Late"
        );
    }

    @FXML
    private void recordAttendance() {

        String attendanceId = attendanceIdField.getText();
        String workerId = workerIdField.getText();
        LocalDate date = datePicker.getValue();
        String status = statusComboBox.getValue();

        if (attendanceId.isEmpty() || workerId.isEmpty()
                || date == null || status == null) {

            showAlert("Please fill in the required fields.");
            return;
        }

        LocalTime checkInTime = null;
        LocalTime checkOutTime = null;

        try {

            if (!status.equals("Absent")) {

                if (checkInTimeField.getText().isEmpty()
                        || checkOutTimeField.getText().isEmpty()) {

                    showAlert("Please enter check-in and check-out times.");
                    return;
                }

                checkInTime = LocalTime.parse(checkInTimeField.getText());
                checkOutTime = LocalTime.parse(checkOutTimeField.getText());

                if (!checkOutTime.isAfter(checkInTime)) {
                    showAlert("Check-out time must be after check-in time.");
                    return;
                }
            }

            AttendanceRecord record = new AttendanceRecord(
                    attendanceId,
                    workerId,
                    date,
                    checkInTime,
                    checkOutTime,
                    status
            );

            attendanceRecords.add(record);

            showAlert("Attendance recorded successfully!");

            attendanceIdField.clear();
            workerIdField.clear();
            datePicker.setValue(null);
            checkInTimeField.clear();
            checkOutTimeField.clear();
            statusComboBox.setValue(null);

        } catch (DateTimeParseException e) {
            showAlert("Enter time in HH:mm format, such as 08:00.");
        }
    }

    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Attendance");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
