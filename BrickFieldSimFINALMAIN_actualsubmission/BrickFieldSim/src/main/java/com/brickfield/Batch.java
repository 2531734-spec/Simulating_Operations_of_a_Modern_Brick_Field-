package com.brickfield;

public class Batch {
    private String id;
    private String stage;   // Moulding, Drying, Firing, Finished
    private int quantity;
    private String history = "";

    public Batch(String id, String stage, int quantity) {
        this.id = id;
        this.stage = stage;
        this.quantity = quantity;
    }

    public void addHistory(String line) {
        history = history + line + "\n";
    }

    public String getId() { return id; }
    public String getStage() { return stage; }
    public int getQuantity() { return quantity; }
    public String getHistory() { return history; }

    public void setStage(String stage) { this.stage = stage; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
