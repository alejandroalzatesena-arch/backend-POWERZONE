package com.powerzone.dto.request;

import jakarta.validation.constraints.NotBlank;

public class ExerciseRequest {

    @NotBlank(message = "El nombre del ejercicio es obligatorio")
    private String name;

    private String description;

    private String muscleGroup;

    public ExerciseRequest() {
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
}
