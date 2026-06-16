package com.powerzone.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.powerzone.model.RoutineExercise;

public interface RoutineExerciseRepository
        extends JpaRepository<RoutineExercise, Long> {

}