package com.brickfield;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

// Inventory Manager - Goal 2: track bricks through production stages
public class InvProductionController {

    private static final List<String> STAGES = List.of("Moulding", "Drying", "Firing", "Finished");

    @FXML private TableView<Batch> tblBatches;
    @FXML private TableColumn<Batch, String> colId;
    @FXML private TableColumn<Batch, String> colStage;
    @FXML private TableColumn<Batch, Integer> colQuantity;
    @FXML private TextArea taHistory;
    @FXML private TextField tfQuantity;
    @FXML private DatePicker dpDate;
    @FXML private Label lblSummary;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colStage.setCellValueFactory(new PropertyValueFactory<>("stage"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        tblBatches.setItems(DataStore.batches);

        tblBatches.getSelectionModel().selectedItemProperty().addListener((obs, oldB, b) -> {
            if (b != null) {
                taHistory.setText(b.getHistory().isEmpty() ? "No stage history yet." : b.getHistory());
            }
        });
        updateSummary();
    }

    // total bricks in each stage
    private void updateSummary() {
        String text = "Totals:  ";
        for (String stage : STAGES) {
            int total = 0;
            for (Batch b : DataStore.batches) {
                if (b.getStage().equals(stage)) {
                    total += b.getQuantity();
                }
            }
            text += stage + ": " + total + "    ";
        }
        lblSummary.setText(text);
    }

    @FXML
    private void handleMove() {
        Batch b = tblBatches.getSelectionModel().getSelectedItem();
        if (b == null) {
            Util.error("Please select a batch.");
            return;
        }
        if (b.getStage().equals("Finished")) {
            Util.error("This batch is already in the last stage (Finished).");
            return;
        }
        Integer qty = Util.toWhole(tfQuantity.getText());
        if (qty == null || qty <= 0) {
            Util.error("Quantity must be a positive whole number.");
            return;
        }
        if (dpDate.getValue() == null) {
            Util.error("Please select a date.");
            return;
        }
        if (qty > b.getQuantity()) {
            Util.error("Quantity cannot be more than the batch quantity (" + b.getQuantity() + ").");
            return;
        }

        String next = STAGES.get(STAGES.indexOf(b.getStage()) + 1);
        b.addHistory(dpDate.getValue() + ": moved " + qty + " bricks from " + b.getStage() + " to " + next);

        if (qty == b.getQuantity()) {
            b.setStage(next);                      // the whole batch moves
        } else {
            b.setQuantity(b.getQuantity() - qty);  // only part moves: make a new batch for it
            Batch moved = new Batch("B" + (DataStore.batches.size() + 1), next, qty);
            moved.addHistory("Split from " + b.getId() + ": " + qty + " bricks now in " + next);
            DataStore.batches.add(moved);
        }

        tblBatches.refresh();
        taHistory.setText(b.getHistory());
        updateSummary();
        tfQuantity.clear();
        Util.info("Batch stage updated successfully.");
    }

    @FXML
    private void handleBack() {
        Nav.go("Dashboard.fxml");
    }
}
