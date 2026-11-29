package com.brickfield;

public class CatalogItem {
    private String supplierId;
    private String name;
    private String category;
    private String unit;
    private double price;
    private double stock;

    public CatalogItem(String supplierId, String name, String category, String unit, double price, double stock) {
        this.supplierId = supplierId;
        this.name = name;
        this.category = category;
        this.unit = unit;
        this.price = price;
        this.stock = stock;
    }

    public String getSupplierId() { return supplierId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getUnit() { return unit; }
    public double getPrice() { return price; }
    public double getStock() { return stock; }

    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setUnit(String unit) { this.unit = unit; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(double stock) { this.stock = stock; }
}
