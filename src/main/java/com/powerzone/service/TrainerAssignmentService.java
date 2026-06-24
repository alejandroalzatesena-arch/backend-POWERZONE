package com.powerzone.service;

import java.util.List;

import com.powerzone.model.TrainerAssignment;

public interface TrainerAssignmentService {

    List<TrainerAssignment> findAll();

    List<TrainerAssignment> findByTrainerId(Long trainerId);

    List<TrainerAssignment> findByUserId(Long userId);

    TrainerAssignment findById(Long id);

    TrainerAssignment save(TrainerAssignment assignment);

    void delete(Long id);
}
