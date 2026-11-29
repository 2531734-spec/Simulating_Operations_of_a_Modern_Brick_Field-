package com.brickfield;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

// Inventory Manager - Goal 5: record stock movements (Stock In / Stock Out)
public class InvStockMovementController {

    @FXML private ComboBox<String> cbItem;
    @FXML private ComboBox<String> cbType;
    @FXML private TextField tfQuantity;
    @FXML private DatePicker dpDate;
    @FXML private TextField tfReason;
    @FXML private TableView<Movement> tblMovements;
    @FXML private TableColumn<Movement, LocalDate> colDate;
    @FXML private TableColumn<Movement, String> colItem;
    @FXML private TableColumn<Movement, String> colType;
    @FXML private TableColumn<Movement, Double> colQuantity;
    @FXML private TableColumn<Movement, String> colReason;

    @FXML
    private void initialize() {
        for (Material m : DataStore.materials) {
            cbItem.getItems().add(m.getName());
        }
        cbType.getItems().addAll("Stock In", "Stock Out");

        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colItem.setCellValueFactory(new PropertyValueFactory<>("item"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colReason.setCellValueFactory(new PropertyValueFactory<>("reason"));
        tblMovements.setItems(DataStore.movements);
    }

    @FXML
    private void handleSubmit() {
        String itemName = cbItem.getValue();
        String type = cbType.getValue();
        LocalDate date = dpDate.getValue();

        if (itemName == null || type == null || date == null
                || Util.isEmpty(tfQuantity.getText()) || Util.isEmpty(tfReason.getText())) {
            Util.error("All fields are required.");
            return;
        }
        Double qty = Util.toNumber(tfQuantity.getText());
        if (qty == null || qty <= 0) {
            Util.error("Quantity must be a positive number.");
            return;
        }

        Material m = DataStore.findMaterial(itemName);
        if (m == null) {
            Util.error("Item not found.");
            return;
        }
        if (type.equals("Stock Out")) {
            if (m.getQuantity() < qty) {
                Util.error("Not enough stock. Available: " + m.getQuantity());
                return;
            }
            m.setQuantity(m.getQuantity() - qty);
        } else {
            m.setQuantity(m.getQuantity() + qty);
        }

        DataStore.movements.add(0, new Movement(date, itemName, type, qty, tfReason.getText().trim()));
        Util.info("Movement saved. New quantity of " + itemName + ": " + m.getQuantity());
        tfQuantity.clear();
        tfReason.clear();
    }

    @FXML
    private void handleBack() {
        Nav.go("Dashboard.fxml");
    }
}
