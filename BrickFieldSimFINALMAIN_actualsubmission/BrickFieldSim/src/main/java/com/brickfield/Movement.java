package com.brickfield;

import java.time.LocalDate;

public class Movement {
    private LocalDate date;
    private String item;
    private String type;   // Stock In, Stock Out, Adjustment
    private double quantity;
    private String reason;

    public Movement(LocalDate date, String item, String type, double quantity, String reason) {
        this.date = date;
        this.item = item;
        this.type = type;
        this.quantity = quantity;
        this.reason = reason;
    }

    public LocalDate getDate() { return date; }
    public String getItem() { return item; }
    public String getType() { return type; }
    public double getQuantity() { return quantity; }
    public String getReason() { return reason; }
}
