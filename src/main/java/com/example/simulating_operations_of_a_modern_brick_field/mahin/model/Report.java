
package com.example.simulating_operations_of_a_modern_brick_field.mahin.model;

import java.time.LocalDate;

public class Report {

    private String reportId;
    private String reportTitle;
    private String reportType;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate reportDate;
    private String generatedBy;
    private String description;

    public Report() {
    }

    public Report(String reportId, String reportTitle, String reportType,
                  LocalDate startDate, LocalDate endDate, LocalDate reportDate,
                  String generatedBy, String description) {

        this.reportId = reportId;
        this.reportTitle = reportTitle;
        this.reportType = reportType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reportDate = reportDate;
        this.generatedBy = generatedBy;
        this.description = description;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getReportTitle() {
        return reportTitle;
    }

    public void setReportTitle(String reportTitle) {
        this.reportTitle = reportTitle;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public String getGeneratedBy() {
        return generatedBy;
    }

    public void setGeneratedBy(String generatedBy) {
        this.generatedBy = generatedBy;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
