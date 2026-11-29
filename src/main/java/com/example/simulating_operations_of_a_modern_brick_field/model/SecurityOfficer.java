package com.example.simulating_operations_of_a_modern_brick_field.model;

public class SecurityOfficer extends Employee {

    private String officerId;
    private String assignedGate;
    private String dutyStatus;

    public SecurityOfficer() {
    }

    public String getOfficerId() {
        return officerId;
    }

    public void setOfficerId(String officerId) {
        this.officerId = officerId;
    }

    public String getAssignedGate() {
        return assignedGate;
    }

    public void setAssignedGate(String assignedGate) {
        this.assignedGate = assignedGate;
    }

    public String getDutyStatus() {
        return dutyStatus;
    }

    public void setDutyStatus(String dutyStatus) {
        this.dutyStatus = dutyStatus;
    }
}
