package com.example.simulating_operations_of_a_modern_brick_field.model;

public class Employee extends User {

    private String employeeId;
    private String designation;
    private String phoneNumber;
    private double salary;

    public Employee() {
    }

    public Employee(String employeeId, String designation,
                    String phoneNumber, double salary) {
        this.employeeId = employeeId;
        this.designation = designation;
        this.phoneNumber = phoneNumber;
        this.salary = salary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

