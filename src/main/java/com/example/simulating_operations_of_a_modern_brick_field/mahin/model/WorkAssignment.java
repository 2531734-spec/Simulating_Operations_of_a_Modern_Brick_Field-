
package com.example.simulating_operations_of_a_modern_brick_field.mahin.model;

import java.io.Serializable;
import java.time.LocalDate;

public class WorkAssignment implements Serializable {

    private String assignmentId;
    private String workerId;
    private String taskDescription;
    private LocalDate assignedDate;
    private LocalDate deadline;
    private String status;

    public WorkAssignment(String assignmentId, String workerId,
                          String taskDescription, LocalDate assignedDate,
                          LocalDate deadline, String status) {

        this.assignmentId = assignmentId;
        this.workerId = workerId;
        this.taskDescription = taskDescription;
        this.assignedDate = assignedDate;
        this.deadline = deadline;
        this.status = status;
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

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
