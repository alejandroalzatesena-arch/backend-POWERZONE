package com.powerzone.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.powerzone.exception.ResourceNotFoundException;
import com.powerzone.model.Routine;
import com.powerzone.repository.RoutineRepository;
import com.powerzone.service.RoutineService;

@Service
public class RoutineServiceImpl implements RoutineService {

    private final RoutineRepository routineRepository;

    public RoutineServiceImpl(RoutineRepository routineRepository) {
        this.routineRepository = routineRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Routine> findAll() {
        return routineRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Routine> findByUserId(Long userId) {
        return routineRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public Routine findById(Long id) {
        return routineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Rutina no encontrada con id: " + id));
    }

    @Override
    @Transactional
    public Routine save(Routine routine) {
        return routineRepository.save(routine);
    }

    @Override
    @Transactional
    public Routine update(Long id, Routine routine) {
        Routine existing = findById(id);
        existing.setName(routine.getName());
        existing.setDescription(routine.getDescription());
        existing.setDurationWeeks(routine.getDurationWeeks());
        return routineRepository.save(existing);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!routineRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Rutina no encontrada con id: " + id);
        }
        routineRepository.deleteById(id);
    }
}
