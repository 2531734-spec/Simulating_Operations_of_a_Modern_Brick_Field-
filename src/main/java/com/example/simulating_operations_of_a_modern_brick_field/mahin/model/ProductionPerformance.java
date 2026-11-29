
package com.example.simulating_operations_of_a_modern_brick_field.mahin.model;

import java.io.Serializable;
import java.time.LocalDate;

public class ProductionPerformance implements Serializable {

    private String productionId;
    private LocalDate productionDate;
    private int plannedBricks;
    private int bricksProduced;
    private int defectiveBricks;
    private String remarks;

    public ProductionPerformance(String productionId, LocalDate productionDate,
                                 int plannedBricks, int bricksProduced,
                                 int defectiveBricks, String remarks) {

        this.productionId = productionId;
        this.productionDate = productionDate;
        this.plannedBricks = plannedBricks;
        this.bricksProduced = bricksProduced;
        this.defectiveBricks = defectiveBricks;
        this.remarks = remarks;
    }

    public String getProductionId() {
        return productionId;
    }

    public void setProductionId(String productionId) {
        this.productionId = productionId;
    }

    public LocalDate getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(LocalDate productionDate) {
        this.productionDate = productionDate;
    }

    public int getPlannedBricks() {
        return plannedBricks;
    }

    public void setPlannedBricks(int plannedBricks) {
        this.plannedBricks = plannedBricks;
    }

    public int getBricksProduced() {
        return bricksProduced;
    }

    public void setBricksProduced(int bricksProduced) {
        this.bricksProduced = bricksProduced;
    }

    public int getDefectiveBricks() {
        return defectiveBricks;
    }

    public void setDefectiveBricks(int defectiveBricks) {
        this.defectiveBricks = defectiveBricks;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
