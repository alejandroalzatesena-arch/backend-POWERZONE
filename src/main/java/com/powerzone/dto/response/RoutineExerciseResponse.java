package com.powerzone.dto.response;

import com.powerzone.model.RoutineExercise;

public class RoutineExerciseResponse {

    private Long id;
    private Long exerciseId;
    private String exerciseName;
    private Integer sets;
    private Integer repetitions;

    public RoutineExerciseResponse() {
    }

    public static RoutineExerciseResponse fromEntity(
            RoutineExercise re) {
        RoutineExerciseResponse r = new RoutineExerciseResponse();
        r.setId(re.getId());
        r.setExerciseId(re.getExercise().getId());
        r.setExerciseName(re.getExercise().getName());
        r.setSets(re.getSets());
        r.setRepetitions(re.getRepetitions());
        return r;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(Long exerciseId) {
        this.exerciseId = exerciseId;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public void setExerciseName(String exerciseName) {
        this.exerciseName = exerciseName;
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
