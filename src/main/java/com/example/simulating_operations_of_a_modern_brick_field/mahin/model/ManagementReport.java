
package com.example.simulating_operations_of_a_modern_brick_field.mahin.model;

import java.time.LocalDate;

public class ManagementReport extends Report {

    private String departmentsIncluded;

    public ManagementReport(String reportId, LocalDate startDate,
                            LocalDate endDate, LocalDate generatedDate,
                            String departmentsIncluded, String reportSummary) {

        super(reportId, "Management Report", "Management",
                startDate, endDate, generatedDate,
                "Managing Director", reportSummary);

        this.departmentsIncluded = departmentsIncluded;
    }

    public String getDepartmentsIncluded() {
        return departmentsIncluded;
    }

    public void setDepartmentsIncluded(String departmentsIncluded) {
        this.departmentsIncluded = departmentsIncluded;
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
