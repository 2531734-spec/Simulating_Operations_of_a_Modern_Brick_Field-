package com.brickfield;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

// Supplier - Goal 3: view pending purchase orders
public class SupPendingOrdersController {

    @FXML private TableView<Order> tblOrders;
    @FXML private TableColumn<Order, String> colId;
    @FXML private TableColumn<Order, LocalDate> colOrderDate;
    @FXML private TableColumn<Order, String> colMaterial;
    @FXML private TableColumn<Order, Double> colQuantity;
    @FXML private TableColumn<Order, LocalDate> colRequestedDate;
    @FXML private TextArea taDetails;

    private final User me = Session.user;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colOrderDate.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
        colMaterial.setCellValueFactory(new PropertyValueFactory<>("material"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colRequestedDate.setCellValueFactory(new PropertyValueFactory<>("requestedDate"));

        // only this supplier's orders with status "Pending"
        tblOrders.setItems(FXCollections.observableArrayList(DataStore.pendingOrdersFor(me.getId())));
    }

    @FXML
    private void handleView() {
        Order o = tblOrders.getSelectionModel().getSelectedItem();
        if (o == null) {
            Util.error("Please select an order.");
            return;
        }
        // verify that the order belongs to this supplier
        if (!o.getSupplierId().equals(me.getId())) {
            Util.error("This order does not belong to you.");
            return;
        }
        taDetails.setText("Order ID: " + o.getId()
                + "\nOrder date: " + o.getOrderDate()
                + "\nMaterial: " + o.getMaterial()
                + "\nQuantity: " + o.getQuantity()
                + "\nUnit price: " + o.getUnitPrice()
                + "\nEstimated value: " + (o.getQuantity() * o.getUnitPrice())
                + "\nRequested delivery date: " + o.getRequestedDate()
                + "\nStatus: " + o.getStatus());
    }

    @FXML
    private void handleBack() {
        Nav.go("Dashboard.fxml");
    }
}
