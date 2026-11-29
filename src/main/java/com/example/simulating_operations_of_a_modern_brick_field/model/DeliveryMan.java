
package com.example.simulating_operations_of_a_modern_brick_field.model;

public class DeliveryMan extends Employee {

    private String deliveryManId;
    private String assignedVehicle;
    private String availabilityStatus;

    public DeliveryMan() {
    }

    public DeliveryMan(String deliveryManId,
                       String assignedVehicle,
                       String availabilityStatus) {
        this.deliveryManId = deliveryManId;
        this.assignedVehicle = assignedVehicle;
        this.availabilityStatus = availabilityStatus;
    }

    public String getDeliveryManId() {
        return deliveryManId;
    }

    public void setDeliveryManId(String deliveryManId) {
        this.deliveryManId = deliveryManId;
    }

    public String getAssignedVehicle() {
        return assignedVehicle;
    }

    public void setAssignedVehicle(String assignedVehicle) {
        this.assignedVehicle = assignedVehicle;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}

