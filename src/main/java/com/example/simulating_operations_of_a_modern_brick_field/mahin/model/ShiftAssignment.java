
package com.example.simulating_operations_of_a_modern_brick_field.mahin.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class ShiftAssignment implements Serializable {

    private String assignmentId;
    private String workerId;
    private LocalDate shiftDate;
    private LocalTime startTime;
    private LocalTime endTime;

    public ShiftAssignment(String assignmentId, String workerId,
                           LocalDate shiftDate, LocalTime startTime,
                           LocalTime endTime) {

        this.assignmentId = assignmentId;
        this.workerId = workerId;
        this.shiftDate = shiftDate;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(String assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getWorkerId() {
        return workerId;
    }

    public void setWorkerId(String workerId) {
        this.workerId = workerId;
    }

    public LocalDate getShiftDate() {
        return shiftDate;
    }

    public void setShiftDate(LocalDate shiftDate) {
        this.shiftDate = shiftDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
}
