package com.powerzone.dto.response;

import java.time.LocalDate;

import com.powerzone.model.TrainerAssignment;

public class TrainerAssignmentResponse {

    private Long id;
    private Long trainerId;
    private String trainerName;
    private Long userId;
    private String userName;
    private LocalDate assignedDate;

    public TrainerAssignmentResponse() {
    }

    public static TrainerAssignmentResponse fromEntity(
            TrainerAssignment ta) {
        TrainerAssignmentResponse r = new TrainerAssignmentResponse();
        r.setId(ta.getId());
        r.setTrainerId(ta.getTrainer().getId());
        r.setTrainerName(ta.getTrainer().getFullName());
        r.setUserId(ta.getUser().getId());
        r.setUserName(ta.getUser().getFullName());
        r.setAssignedDate(ta.getAssignedDate());
        return r;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(Long trainerId) {
        this.trainerId = trainerId;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }
}
