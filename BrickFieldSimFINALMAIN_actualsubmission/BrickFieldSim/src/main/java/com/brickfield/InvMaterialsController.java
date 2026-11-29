package com.brickfield;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

// Inventory Manager - Goal 1: view current quantities, add / update / delete materials
public class InvMaterialsController {

    @FXML private TableView<Material> tblMaterials;
    @FXML private TableColumn<Material, String> colName;
    @FXML private TableColumn<Material, String> colCategory;
    @FXML private TableColumn<Material, Double> colQuantity;
    @FXML private TableColumn<Material, String> colUnit;
    @FXML private TextField tfName;
    @FXML private TextField tfCategory;
    @FXML private TextField tfQuantity;
    @FXML private TextField tfUnit;

    @FXML
    private void initialize() {
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colUnit.setCellValueFactory(new PropertyValueFactory<>("unit"));
        tblMaterials.setItems(DataStore.materials);

        // when a row is selected, show it in the text fields
        tblMaterials.getSelectionModel().selectedItemProperty().addListener((obs, oldM, m) -> {
            if (m != null) {
                tfName.setText(m.getName());
                tfCategory.setText(m.getCategory());
                tfQuantity.setText(String.valueOf(m.getQuantity()));
                tfUnit.setText(m.getUnit());
            }
        });
    }

    // returns true if the form is valid
    private boolean formIsValid() {
        if (Util.isEmpty(tfName.getText()) || Util.isEmpty(tfCategory.getText())
                || Util.isEmpty(tfQuantity.getText()) || Util.isEmpty(tfUnit.getText())) {
            Util.error("All fields are required.");
            return false;
        }
        Double qty = Util.toNumber(tfQuantity.getText());
        if (qty == null || qty < 0) {
            Util.error("Quantity must be a non-negative number.");
            return false;
        }
        return true;
    }

    @FXML
    private void handleAdd() {
        if (!formIsValid()) {
            return;
        }
        String name = tfName.getText().trim();
        if (DataStore.findMaterial(name) != null) {
            Util.error("This material already exists.");
            return;
        }
        double qty = Util.toNumber(tfQuantity.getText());
        DataStore.materials.add(new Material(name, tfCategory.getText().trim(), tfUnit.getText().trim(), qty));
        Util.info("Material added successfully.");
        handleClear();
    }

    @FXML
    private void handleUpdate() {
        Material selected = tblMaterials.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Util.error("Please select a material to update.");
            return;
        }
        if (!formIsValid()) {
            return;
        }
        String name = tfName.getText().trim();
        Material other = DataStore.findMaterial(name);
        if (other != null && other != selected) {
            Util.error("Another material with this name already exists.");
            return;
        }
        selected.setName(name);
        selected.setCategory(tfCategory.getText().trim());
        selected.setUnit(tfUnit.getText().trim());
        selected.setQuantity(Util.toNumber(tfQuantity.getText()));
        tblMaterials.refresh();
        Util.info("Material updated successfully.");
    }

    @FXML
    private void handleDelete() {
        Material selected = tblMaterials.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Util.error("Please select a material to delete.");
            return;
        }
        if (Util.confirm("Delete \"" + selected.getName() + "\"?")) {
            DataStore.materials.remove(selected);
            Util.info("Material deleted.");
            handleClear();
        }
    }

    @FXML
    private void handleClear() {
        tfName.clear();
        tfCategory.clear();
        tfQuantity.clear();
        tfUnit.clear();
        tblMaterials.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleBack() {
        Nav.go("Dashboard.fxml");
    }
}
