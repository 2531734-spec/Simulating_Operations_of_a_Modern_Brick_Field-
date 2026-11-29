package com.example.simulating_operations_of_a_modern_brick_field.service;

import com.example.simulating_operations_of_a_modern_brick_field.model.SecurityRecord;
import java.util.ArrayList;

public class SecurityService {

    private ArrayList<SecurityRecord> records = new ArrayList<>();

    private String saveRecord(String goal, String subject,
                              String details, String status) {

        SecurityRecord record =
                new SecurityRecord(goal, subject, details, status);

        records.add(record);

        return goal + " recorded successfully.";
    }

    // Goal 1
    public String personnelEntryExit(String name, String details) {
        return saveRecord("Personnel Entry and Exit",
                name, details, "Recorded");
    }

    // Goal 2
    public String vehicleEntryExit(String vehicle, String details) {
        return saveRecord("Vehicle Entry and Exit",
                vehicle, details, "Recorded");
    }

    // Goal 3
    public String verifyVisitor(String name, String details) {
        return saveRecord("Visitor Verification",
                name, details, "Verified");
    }

    // Goal 4
    public String verifyDeliveryVehicle(String vehicle, String details) {
        return saveRecord("Delivery Vehicle Verification",
                vehicle, details, "Verified");
    }

    // Goal 5
    public String monitorRestrictedArea(String area, String details) {
        return saveRecord("Restricted Area Monitoring",
                area, details, "Monitored");
    }

    // Goal 6
    public String recordIncident(String incident, String details) {
        return saveRecord("Security Incident",
                incident, details, "Reported");
    }

    // Goal 7
    public String emergencyAccess(String person, String details) {
        return saveRecord("Emergency Site Access",
                person, details, "Recorded");
    }

    // Goal 8
    public ArrayList<SecurityRecord> viewReports() {
        return records;
    }
}
