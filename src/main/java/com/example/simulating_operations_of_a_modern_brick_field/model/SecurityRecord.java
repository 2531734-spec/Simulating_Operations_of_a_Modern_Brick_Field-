package com.example.simulating_operations_of_a_modern_brick_field.model;

public class SecurityRecord {

    private String goal;
    private String subject;
    private String details;
    private String status;

    public SecurityRecord(String goal, String subject,
                          String details, String status) {
        this.goal = goal;
        this.subject = subject;
        this.details = details;
        this.status = status;
    }

    public String getGoal() {
        return goal;
    }

    public String getSubject() {
        return subject;
    }

    public String getDetails() {
        return details;
    }

    public String getStatus() {
        return status;
    }
}
