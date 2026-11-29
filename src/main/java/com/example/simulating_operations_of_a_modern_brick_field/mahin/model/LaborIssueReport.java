
package com.example.simulating_operations_of_a_modern_brick_field.mahin.model;

import java.time.LocalDate;

public class LaborIssueReport {

    private String reportId;
    private String issueType;
    private String workArea;
    private int numberOfWorkersAffected;
    private LocalDate reportDate;
    private String issueDescription;
    private String status;

    public LaborIssueReport(String reportId, String issueType,
                            String workArea, int numberOfWorkersAffected,
                            LocalDate reportDate, String issueDescription,
                            String status) {

        this.reportId = reportId;
        this.issueType = issueType;
        this.workArea = workArea;
        this.numberOfWorkersAffected = numberOfWorkersAffected;
        this.reportDate = reportDate;
        this.issueDescription = issueDescription;
        this.status = status;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getIssueType() {
        return issueType;
    }

    public void setIssueType(String issueType) {
        this.issueType = issueType;
    }

    public String getWorkArea() {
        return workArea;
    }

    public void setWorkArea(String workArea) {
        this.workArea = workArea;
    }

    public int getNumberOfWorkersAffected() {
        return numberOfWorkersAffected;
    }

    public void setNumberOfWorkersAffected(int numberOfWorkersAffected) {
        this.numberOfWorkersAffected = numberOfWorkersAffected;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public void setIssueDescription(String issueDescription) {
        this.issueDescription = issueDescription;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
