package com.powerzone.dto.request;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RoutineRequest {

    @NotBlank(message = "El nombre de la rutina es obligatorio")
    private String name;

    private String description;

    @NotNull(message = "La duración en semanas es obligatoria")
    private Integer durationWeeks;

    private List<RoutineExerciseItem> exercises;

    public RoutineRequest() {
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

    public List<RoutineExerciseItem> getExercises() {
        return exercises;
    }

    public void setExercises(List<RoutineExerciseItem> exercises) {
        this.exercises = exercises;
    }

    public static class RoutineExerciseItem {

        @NotNull(message = "El ID del ejercicio es obligatorio")
        private Long exerciseId;

        @NotNull(message = "El número de series es obligatorio")
        private Integer sets;

        @NotNull(message = "El número de repeticiones es obligatorio")
        private Integer repetitions;

        public RoutineExerciseItem() {
        }

        public Long getExerciseId() {
            return exerciseId;
        }

        public void setExerciseId(Long exerciseId) {
            this.exerciseId = exerciseId;
        }

        public Integer getSets() {
            return sets;
        }

        public void setSets(Integer sets) {
            this.sets = sets;
        }

        public Integer getRepetitions() {
            return repetitions;
        }

        public void setRepetitions(Integer repetitions) {
            this.repetitions = repetitions;
        }
    }
}
