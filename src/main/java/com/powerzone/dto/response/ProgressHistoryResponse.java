package com.powerzone.dto.response;

import java.time.LocalDate;

import com.powerzone.model.ProgressHistory;

public class ProgressHistoryResponse {

    private Long id;
    private Double weight;
    private Double bodyFat;
    private String notes;
    private LocalDate progressDate;
    private Long userId;

    public ProgressHistoryResponse() {
    }

    public static ProgressHistoryResponse fromEntity(
            ProgressHistory ph) {
        ProgressHistoryResponse r = new ProgressHistoryResponse();
        r.setId(ph.getId());
        r.setWeight(ph.getWeight());
        r.setBodyFat(ph.getBodyFat());
        r.setNotes(ph.getNotes());
        r.setProgressDate(ph.getProgressDate());
        r.setUserId(ph.getUser().getId());
        return r;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
