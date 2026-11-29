package com.brickfield;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

// Inventory Manager - Goal 4: define a minimum quantity for each raw material or brick grade
public class InvMinLevelsController {

    @FXML private TableView<Material> tblItems;
    @FXML private TableColumn<Material, String> colName;
    @FXML private TableColumn<Material, Double> colQuantity;
    @FXML private TableColumn<Material, Double> colMinimum;
    @FXML private TableColumn<Material, String> colStatus;
    @FXML private TextField tfMinimum;

    @FXML
    private void initialize() {
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colMinimum.setCellValueFactory(new PropertyValueFactory<>("minimum"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        tblItems.setItems(DataStore.materials);

        // highlight rows that are below the minimum level
        tblItems.setRowFactory(tv -> new TableRow<Material>() {
            @Override
            protected void updateItem(Material m, boolean empty) {
                super.updateItem(m, empty);
                if (m == null || empty) {
                    setStyle("");
                } else if (m.getQuantity() < m.getMinimum()) {
                    setStyle("-fx-background-color: #ffd6d6;");
                } else {
                    setStyle("");
                }
            }
        });

        tblItems.getSelectionModel().selectedItemProperty().addListener((obs, oldM, m) -> {
            if (m != null) {
                tfMinimum.setText(String.valueOf(m.getMinimum()));
            }
        });
    }

    @FXML
    private void handleSetMinimum() {
        Material m = tblItems.getSelectionModel().getSelectedItem();
        if (m == null) {
            Util.error("Please select an item.");
            return;
        }
        Double min = Util.toNumber(tfMinimum.getText());
        if (min == null || min < 0) {
            Util.error("Minimum must be a non-negative number.");
            return;
        }
        m.setMinimum(min);
        tblItems.refresh();
        Util.info("Minimum level saved.");
    }

    @FXML
    private void handleBack() {
        Nav.go("Dashboard.fxml");
    }
}
