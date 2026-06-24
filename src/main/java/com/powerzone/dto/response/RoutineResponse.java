package com.powerzone.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import com.powerzone.model.Routine;

public class RoutineResponse {

    private Long id;
    private String name;
    private String description;
    private Integer durationWeeks;
    private LocalDateTime createdAt;
    private Long userId;
    private List<RoutineExerciseResponse> exercises;

    public RoutineResponse() {
    }

    public static RoutineResponse fromEntity(Routine routine) {
        RoutineResponse r = new RoutineResponse();
        r.setId(routine.getId());
        r.setName(routine.getName());
        r.setDescription(routine.getDescription());
        r.setDurationWeeks(routine.getDurationWeeks());
        r.setCreatedAt(routine.getCreatedAt());
        r.setUserId(routine.getUser().getId());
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

    public Integer getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(Integer durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<RoutineExerciseResponse> getExercises() {
        return exercises;
    }

    public void setExercises(List<RoutineExerciseResponse> exercises) {
        this.exercises = exercises;
    }
}
