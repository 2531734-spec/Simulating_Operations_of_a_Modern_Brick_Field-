
package com.example.simulating_operations_of_a_modern_brick_field.mahin.model;

import java.io.Serializable;

public class Worker implements Serializable {

    private String workerId;
    private String name;
    private String contact;
    private String jobRole;
    private String department;
    private String status;

    public Worker(String workerId, String name, String contact,
                  String jobRole, String department, String status) {

        this.workerId = workerId;
        this.name = name;
        this.contact = contact;
        this.jobRole = jobRole;
        this.department = department;
        this.status = status;
    }

    public String getWorkerId() {
        return workerId;
    }

    public void setWorkerId(String workerId) {
        this.workerId = workerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
