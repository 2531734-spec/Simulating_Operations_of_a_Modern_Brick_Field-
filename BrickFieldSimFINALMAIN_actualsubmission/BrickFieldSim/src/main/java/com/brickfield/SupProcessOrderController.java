package com.brickfield;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

// Supplier - Goal 4: process purchase orders (accept, reject, propose modification)
public class SupProcessOrderController {

    @FXML private TableView<Order> tblOrders;
    @FXML private TableColumn<Order, String> colId;
    @FXML private TableColumn<Order, String> colMaterial;
    @FXML private TableColumn<Order, Double> colQuantity;
    @FXML private TableColumn<Order, LocalDate> colRequestedDate;
    @FXML private Label lblInfo;
    @FXML private TextField tfReason;
    @FXML private TextField tfRevQty;
    @FXML private DatePicker dpRevDate;
    @FXML private TextField tfNote;

    private final User me = Session.user;
    private final ObservableList<Order> pending = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMaterial.setCellValueFactory(new PropertyValueFactory<>("material"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colRequestedDate.setCellValueFactory(new PropertyValueFactory<>("requestedDate"));
        tblOrders.setItems(pending);
        loadOrders();

        // show the available stock when an order is selected
        tblOrders.getSelectionModel().selectedItemProperty().addListener((obs, o, order) -> {
            if (order != null) {
                lblInfo.setText("Available stock of " + order.getMaterial() + ": " + stockOf(order));
            }
        });
    }

    private void loadOrders() {
        pending.setAll(DataStore.pendingOrdersFor(me.getId()));
    }

    private double stockOf(Order o) {
        CatalogItem c = DataStore.findCatalogItem(me.getId(), o.getMaterial());
        return c == null ? 0 : c.getStock();
    }

    private void afterAction() {
        loadOrders();
        tfReason.clear();
        tfRevQty.clear();
        tfNote.clear();
        dpRevDate.setValue(null);
        lblInfo.setText("");
    }

    @FXML
    private void handleAccept() {
        Order o = tblOrders.getSelectionModel().getSelectedItem();
        if (o == null) {
            Util.error("Please select an order.");
            return;
        }
        if (o.getQuantity() > stockOf(o)) {
            Util.error("The requested quantity (" + o.getQuantity() + ") is more than your available stock ("
                    + stockOf(o) + ").");
            return;
        }
        o.setStatus("Accepted");
        afterAction();
        Util.info("Order " + o.getId() + " accepted.");
    }

    @FXML
    private void handleReject() {
        Order o = tblOrders.getSelectionModel().getSelectedItem();
        if (o == null) {
            Util.error("Please select an order.");
            return;
        }
        if (Util.isEmpty(tfReason.getText())) {
            Util.error("Please enter the reason for rejection.");
            return;
        }
        o.setStatus("Rejected");
        o.setNote("Rejected: " + tfReason.getText().trim());
        afterAction();
        Util.info("Order " + o.getId() + " rejected.");
    }

    @FXML
    private void handleModify() {
        Order o = tblOrders.getSelectionModel().getSelectedItem();
        if (o == null) {
            Util.error("Please select an order.");
            return;
        }
        Double qty = Util.toNumber(tfRevQty.getText());
        if (qty == null || qty <= 0) {
            Util.error("Revised quantity must be a positive number.");
            return;
        }
        LocalDate date = dpRevDate.getValue();
        if (date == null || date.isBefore(LocalDate.now())) {
            Util.error("Please select a delivery date that is not in the past.");
            return;
        }
        if (qty > stockOf(o)) {
            Util.error("Revised quantity is more than your available stock (" + stockOf(o) + ").");
            return;
        }
        o.setStatus("Modification Proposed");
        o.setNote("Proposed quantity " + qty + ", delivery on " + date + ". " + tfNote.getText().trim());
        afterAction();
        Util.info("Modification proposed for order " + o.getId() + ".");
    }

    @FXML
    private void handleBack() {
        Nav.go("Dashboard.fxml");
    }
}
