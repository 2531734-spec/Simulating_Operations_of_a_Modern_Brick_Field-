package com.brickfield;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

// Supplier - Goal 2: update material catalog (add, edit, remove, unit pricing)
public class SupCatalogController {

    @FXML private TableView<CatalogItem> tblCatalog;
    @FXML private TableColumn<CatalogItem, String> colName;
    @FXML private TableColumn<CatalogItem, String> colCategory;
    @FXML private TableColumn<CatalogItem, String> colUnit;
    @FXML private TableColumn<CatalogItem, Double> colPrice;
    @FXML private TableColumn<CatalogItem, Double> colStock;
    @FXML private TextField tfName;
    @FXML private ComboBox<String> cbCategory;
    @FXML private TextField tfUnit;
    @FXML private TextField tfPrice;
    @FXML private TextField tfStock;

    private final User me = Session.user;
    private final ObservableList<CatalogItem> items = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colUnit.setCellValueFactory(new PropertyValueFactory<>("unit"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        tblCatalog.setItems(items);

        // the supplier can only choose categories they are authorized for
        for (String c : new String[]{"Clay", "Coal", "Sand", "Firewood"}) {
            if (me.hasCategory(c)) {
                cbCategory.getItems().add(c);
            }
        }
        loadItems();

        tblCatalog.getSelectionModel().selectedItemProperty().addListener((obs, o, c) -> {
            if (c != null) {
                tfName.setText(c.getName());
                cbCategory.setValue(c.getCategory());
                tfUnit.setText(c.getUnit());
                tfPrice.setText(String.valueOf(c.getPrice()));
                tfStock.setText(String.valueOf(c.getStock()));
            }
        });
    }

    private void loadItems() {
        items.clear();
        for (CatalogItem c : DataStore.catalog) {
            if (c.getSupplierId().equals(me.getId())) {
                items.add(c);
            }
        }
    }

    // checks the form, shows an error and returns false if something is wrong
    private boolean formIsValid() {
        if (Util.isEmpty(tfName.getText()) || cbCategory.getValue() == null || Util.isEmpty(tfUnit.getText())
                || Util.isEmpty(tfPrice.getText()) || Util.isEmpty(tfStock.getText())) {
            Util.error("All fields are required.");
            return false;
        }
        Double price = Util.toNumber(tfPrice.getText());
        if (price == null || price <= 0) {
            Util.error("Price must be a positive number.");
            return false;
        }
        Double stock = Util.toNumber(tfStock.getText());
        if (stock == null || stock < 0) {
            Util.error("Available stock must be a non-negative number.");
            return false;
        }
        if (!me.hasCategory(cbCategory.getValue())) {
            Util.error("You are not authorized to supply this category.");
            return false;
        }
        return true;
    }

    private void clearFields() {
        tfName.clear();
        cbCategory.setValue(null);
        tfUnit.clear();
        tfPrice.clear();
        tfStock.clear();
        tblCatalog.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleAdd() {
        if (!formIsValid()) {
            return;
        }
        String name = tfName.getText().trim();
        if (DataStore.findCatalogItem(me.getId(), name) != null) {
            Util.error("This material is already in your catalog.");
            return;
        }
        DataStore.catalog.add(new CatalogItem(me.getId(), name, cbCategory.getValue(), tfUnit.getText().trim(),
                Util.toNumber(tfPrice.getText()), Util.toNumber(tfStock.getText())));
        loadItems();
        clearFields();
        Util.info("Material added to the catalog.");
    }

    @FXML
    private void handleUpdate() {
        CatalogItem selected = tblCatalog.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Util.error("Please select a material to update.");
            return;
        }
        if (!formIsValid()) {
            return;
        }
        String name = tfName.getText().trim();
        CatalogItem other = DataStore.findCatalogItem(me.getId(), name);
        if (other != null && other != selected) {
            Util.error("Another material with this name is already in your catalog.");
            return;
        }
        selected.setName(name);
        selected.setCategory(cbCategory.getValue());
        selected.setUnit(tfUnit.getText().trim());
        selected.setPrice(Util.toNumber(tfPrice.getText()));
        selected.setStock(Util.toNumber(tfStock.getText()));
        tblCatalog.refresh();
        Util.info("Catalog updated.");
    }

    @FXML
    private void handleRemove() {
        CatalogItem selected = tblCatalog.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Util.error("Please select a material to remove.");
            return;
        }
        // a material that is part of an open purchase order cannot be removed
        for (Order o : DataStore.orders) {
            boolean open = o.getStatus().equals("Pending") || o.getStatus().equals("Accepted")
                    || o.getStatus().equals("Modification Proposed");
            if (o.getSupplierId().equals(me.getId()) && o.getMaterial().equalsIgnoreCase(selected.getName()) && open) {
                Util.error("Cannot remove: this material is part of the open purchase order " + o.getId() + ".");
                return;
            }
        }
        if (Util.confirm("Remove \"" + selected.getName() + "\" from your catalog?")) {
            DataStore.catalog.remove(selected);
            loadItems();
            clearFields();
            Util.info("Material removed.");
        }
    }

    @FXML
    private void handleBack() {
        Nav.go("Dashboard.fxml");
    }
}
