package com.brickfield;

import java.time.LocalDate;

// A purchase order sent to a supplier.
public class Order {
    private String id;
    private String supplierId;
    private String material;
    private double quantity;
    private LocalDate orderDate;
    private LocalDate requestedDate;
    private double unitPrice;
    private String status = "Pending";   // Pending, Accepted, Rejected, Modification Proposed
    private String note = "";

    public Order(String id, String supplierId, String material, double quantity,
                 LocalDate orderDate, LocalDate requestedDate, double unitPrice) {
        this.id = id;
        this.supplierId = supplierId;
        this.material = material;
        this.quantity = quantity;
        this.orderDate = orderDate;
        this.requestedDate = requestedDate;
        this.unitPrice = unitPrice;
    }

    public String getId() { return id; }
    public String getSupplierId() { return supplierId; }
    public String getMaterial() { return material; }
    public double getQuantity() { return quantity; }
    public LocalDate getOrderDate() { return orderDate; }
    public LocalDate getRequestedDate() { return requestedDate; }
    public double getUnitPrice() { return unitPrice; }
    public String getStatus() { return status; }
    public String getNote() { return note; }

    public void setStatus(String status) { this.status = status; }
    public void setNote(String note) { this.note = note; }
}
