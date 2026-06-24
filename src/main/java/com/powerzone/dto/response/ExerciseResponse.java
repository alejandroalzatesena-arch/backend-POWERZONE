package com.powerzone.dto.response;

import java.time.LocalDateTime;

import com.powerzone.model.Exercise;

public class ExerciseResponse {

    private Long id;
    private String name;
    private String description;
    private String muscleGroup;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ExerciseResponse() {
    }

    public static ExerciseResponse fromEntity(Exercise exercise) {
        ExerciseResponse r = new ExerciseResponse();
        r.setId(exercise.getId());
        r.setName(exercise.getName());
        r.setDescription(exercise.getDescription());
        r.setMuscleGroup(exercise.getMuscleGroup());
        r.setCreatedAt(exercise.getCreatedAt());
        r.setUpdatedAt(exercise.getUpdatedAt());
        return r;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMuscleGroup() {
        return muscleGroup;
    }

    public void setMuscleGroup(String muscleGroup) {
        this.muscleGroup = muscleGroup;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
