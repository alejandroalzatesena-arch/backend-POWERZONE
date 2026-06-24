package com.powerzone.dto.request;

import jakarta.validation.constraints.NotNull;

public class TrainerAssignmentRequest {

    @NotNull(message = "El ID del entrenador es obligatorio")
    private Long trainerId;

    @NotNull(message = "El ID del usuario es obligatorio")
    private Long userId;

    public TrainerAssignmentRequest() {
    }

    public Long getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(Long trainerId) {
        this.trainerId = trainerId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
