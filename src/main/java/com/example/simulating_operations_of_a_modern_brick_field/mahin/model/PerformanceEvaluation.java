
package com.example.simulating_operations_of_a_modern_brick_field.mahin.model;

import java.io.Serializable;
import java.time.LocalDate;

public class PerformanceEvaluation implements Serializable {

    private String evaluationId;
    private String workerId;
    private String evaluatorName;
    private LocalDate evaluationDate;
    private double score;
    private String feedback;

    public PerformanceEvaluation(String evaluationId, String workerId,
                                 String evaluatorName, LocalDate evaluationDate,
                                 double score, String feedback) {

        this.evaluationId = evaluationId;
        this.workerId = workerId;
        this.evaluatorName = evaluatorName;
        this.evaluationDate = evaluationDate;
        this.score = score;
        this.feedback = feedback;
    }

    public String getEvaluationId() {
        return evaluationId;
    }

    public void setEvaluationId(String evaluationId) {
        this.evaluationId = evaluationId;
    }

    public String getWorkerId() {
        return workerId;
    }

    public void setWorkerId(String workerId) {
        this.workerId = workerId;
    }

    public String getEvaluatorName() {
        return evaluatorName;
    }

    public void setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
    }

    public LocalDate getEvaluationDate() {
        return evaluationDate;
    }

    public void setEvaluationDate(LocalDate evaluationDate) {
        this.evaluationDate = evaluationDate;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}
