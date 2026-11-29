
package com.example.simulating_operations_of_a_modern_brick_field.mahin.model;

import java.time.LocalDate;

public class LaborReport extends Report {

    private String reportSections;

    public LaborReport(String reportId, LocalDate startDate,
                       LocalDate endDate, LocalDate generatedDate,
                       String reportSections, String reportSummary) {

        super(reportId, "Labor Report", "Labor",
                startDate, endDate, generatedDate,
                "Labor Supervisor", reportSummary);

        this.reportSections = reportSections;
    }

    public String getReportSections() {
        return reportSections;
    }

    public void setReportSections(String reportSections) {
        this.reportSections = reportSections;
    }

    public String getReportSummary() {
        return getDescription();
    }

    public void setReportSummary(String reportSummary) {
        setDescription(reportSummary);
    }

    public LocalDate getGeneratedDate() {
        return getReportDate();
    }

    public void setGeneratedDate(LocalDate generatedDate) {
        setReportDate(generatedDate);
    }
}
