package com.powerzone.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ProgressHistoryRequest {

    private Double weight;

    private Double bodyFat;

    private String notes;

    private LocalDate progressDate;

    public ProgressHistoryRequest() {
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getBodyFat() {
        return bodyFat;
    }

    public void setBodyFat(Double bodyFat) {
        this.bodyFat = bodyFat;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDate getProgressDate() {
        return progressDate;
    }

    public void setProgressDate(LocalDate progressDate) {
        this.progressDate = progressDate;
    }
}
