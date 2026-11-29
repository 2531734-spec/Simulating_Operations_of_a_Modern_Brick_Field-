package com.brickfield;

public class Material {
    private String name;
    private String category;
    private String unit;
    private double quantity;
    private double minimum;

    public Material(String name, String category, String unit, double quantity) {
        this.name = name;
        this.category = category;
        this.unit = unit;
        this.quantity = quantity;
        this.minimum = 0;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getUnit() { return unit; }
    public double getQuantity() { return quantity; }
    public double getMinimum() { return minimum; }

    public String getStatus() {
        return quantity < minimum ? "Below minimum" : "OK";
    }

    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setUnit(String unit) { this.unit = unit; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
    public void setMinimum(double minimum) { this.minimum = minimum; }
}
