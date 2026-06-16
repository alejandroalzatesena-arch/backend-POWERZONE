package com.powerzone.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.powerzone.model.Exercise;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

}