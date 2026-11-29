
package com.example.simulating_operations_of_a_modern_brick_field.mahin.controller;

import com.example.simulating_operations_of_a_modern_brick_field.mahin.model.Worker;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class WorkerRegistrationController {

    @FXML
    private TextField workerIdField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField contactField;

    @FXML
    private ComboBox<String> jobRoleComboBox;

    @FXML
    private ComboBox<String> departmentComboBox;

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private Label messageLabel;

    @FXML
    private Button registerButton;

    // Stores registered workers
    public static ArrayList<Worker> workers = new ArrayList<>();

    @FXML
    public void initialize() {

        jobRoleComboBox.getItems().addAll(
                "Supervisor",
                "Laborer"
        );

        departmentComboBox.getItems().addAll(
                "Admin",
                "Supervisor",
                "Inventory"
        );

        statusComboBox.getItems().addAll(
                "Active",
                "Inactive"
        );

        statusComboBox.setValue("Active");
    }

    @FXML
    private void registerWorker() {

        String workerId = workerIdField.getText();
        String name = nameField.getText();
        String contact = contactField.getText();
        String jobRole = jobRoleComboBox.getValue();
        String department = departmentComboBox.getValue();
        String status = statusComboBox.getValue();

        if (workerId.isEmpty() || name.isEmpty()
                || contact.isEmpty() || jobRole == null
                || department == null || status == null) {

            showAlert("Please fill in all fields.");
            return;
        }

        for (Worker worker : workers) {
            if (worker.getWorkerId().equals(workerId)) {
                showAlert("Worker ID already exists.");
                return;
            }
        }

        Worker worker = new Worker(
                workerId,
                name,
                contact,
                jobRole,
                department,
                status
        );

        workers.add(worker);

        showAlert("Worker registered successfully!");

        workerIdField.clear();
        nameField.clear();
        contactField.clear();
        jobRoleComboBox.setValue(null);
        departmentComboBox.setValue(null);
        statusComboBox.setValue("Active");
    }

    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Worker Registration");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
