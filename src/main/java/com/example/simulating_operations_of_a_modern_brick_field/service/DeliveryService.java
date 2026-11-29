package com.example.simulating_operations_of_a_modern_brick_field.service;

import com.example.simulating_operations_of_a_modern_brick_field.model.DeliveryRecord;
import java.util.ArrayList;

public class DeliveryService {

    private ArrayList<DeliveryRecord> deliveryRecords = new ArrayList<>();

    public DeliveryService() {
        DeliveryRecord r1 = new DeliveryRecord();
        r1.setOrderNumber("ORD-001");
        r1.setCustomerName("ABC Construction");
        r1.setDeliveryAddress("Dhaka");
        r1.setProductType("Red Brick");
        r1.setDeliveryDate("2026-11-30");
        r1.setDeliveryStatus("Assigned");
        r1.setDeliveryManId("5");
        r1.setRequiredQuantity(1000);
        r1.setAvailableStock(1500);
        deliveryRecords.add(r1);

        DeliveryRecord r2 = new DeliveryRecord();
        r2.setOrderNumber("ORD-002");
        r2.setCustomerName("XYZ Builders");
        r2.setDeliveryAddress("Gazipur");
        r2.setProductType("Normal Brick");
        r2.setDeliveryDate("2026-12-01");
        r2.setDeliveryStatus("Assigned");
        r2.setDeliveryManId("5");
        r2.setRequiredQuantity(800);
        r2.setAvailableStock(1000);
        deliveryRecords.add(r2);

        DeliveryRecord r3 = new DeliveryRecord();
        r3.setOrderNumber("ORD-003");
        r3.setCustomerName("City Developers");
        r3.setDeliveryAddress("Narayanganj");
        r3.setProductType("Red Brick");
        r3.setDeliveryDate("2026-12-02");
        r3.setDeliveryStatus("Assigned");
        r3.setDeliveryManId("7");
        r3.setRequiredQuantity(500);
        r3.setAvailableStock(700);
        deliveryRecords.add(r3);
    }

    public ArrayList<DeliveryRecord> viewAssignedSchedule(String id) {
        ArrayList<DeliveryRecord> result = new ArrayList<>();

        for (DeliveryRecord record : deliveryRecords) {
            if (id.equals(record.getDeliveryManId())) {
                result.add(record);
            }
        }
        return result;
    }

    public String confirmVehicleReadiness(String status) {
        return "Vehicle Readiness: " + status;
    }

    public String confirmDispatchDocuments(boolean available) {
        if (available) {
            return "Dispatch documents confirmed.";
        }
        return "Dispatch documents are missing.";
    }

    public String confirmBrickLoading(int required, int loaded) {
        if (loaded < 0 || loaded > required) {
            return "Invalid loading quantity.";
        }

        for (DeliveryRecord r : deliveryRecords) {
            if (r.getDeliveryManId().equals("5")) {
                r.setLoadedQuantity(loaded);
                break;
            }
        }

        return "Brick loading confirmed: " + loaded;
    }

    public String updateDeliveryProgress(String progress) {
        for (DeliveryRecord r : deliveryRecords) {
            if (r.getDeliveryManId().equals("5")) {
                r.setDeliveryStatus(progress);
                break;
            }
        }
        return "Delivery progress updated: " + progress;
    }

    public String confirmCustomerDelivery(int dispatched, int delivered) {
        if (delivered < 0 || delivered > dispatched) {
            return "Invalid delivered quantity.";
        }

        int pending = dispatched - delivered;

        for (DeliveryRecord r : deliveryRecords) {
            if (r.getDeliveryManId().equals("5")) {
                r.setDeliveredQuantity(delivered);
                r.setPendingQuantity(pending);
                break;
            }
        }

        return "Delivered: " + delivered + ", Pending: " + pending;
    }

    public String recordDeliveryException(String reason, int returned) {
        if (returned < 0) {
            return "Invalid returned quantity.";
        }

        for (DeliveryRecord r : deliveryRecords) {
            if (r.getDeliveryManId().equals("5")) {
                r.setReturnedQuantity(returned);
                r.setDeliveryStatus("Exception: " + reason);
                break;
            }
        }

        return "Exception recorded: " + reason
                + ", Returned quantity: " + returned;
    }

    public ArrayList<DeliveryRecord> viewDeliveryHistory() {
        return deliveryRecords;
    }
}
