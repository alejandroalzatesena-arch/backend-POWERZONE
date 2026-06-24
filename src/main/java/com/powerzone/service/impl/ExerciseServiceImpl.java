package com.powerzone.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.powerzone.exception.ResourceNotFoundException;
import com.powerzone.model.Exercise;
import com.powerzone.repository.ExerciseRepository;
import com.powerzone.service.ExerciseService;

@Service
public class ExerciseServiceImpl implements ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public ExerciseServiceImpl(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Exercise> findAll() {
        return exerciseRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Exercise findById(Long id) {
        return exerciseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Ejercicio no encontrado con id: " + id));
    }

    @Override
    @Transactional
    public Exercise save(Exercise exercise) {
        return exerciseRepository.save(exercise);
    }

    @Override
    @Transactional
    public Exercise update(Long id, Exercise exercise) {
        Exercise existing = findById(id);
        existing.setName(exercise.getName());
        existing.setDescription(exercise.getDescription());
        existing.setMuscleGroup(exercise.getMuscleGroup());
        return exerciseRepository.save(existing);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!exerciseRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Ejercicio no encontrado con id: " + id);
        }
        exerciseRepository.deleteById(id);
    }
}
