package com.powerzone.service;

import java.util.List;

import com.powerzone.model.Exercise;

public interface ExerciseService {

    List<Exercise> findAll();

    Exercise findById(Long id);

    Exercise save(Exercise exercise);

    Exercise update(Long id, Exercise exercise);

    void delete(Long id);
}
