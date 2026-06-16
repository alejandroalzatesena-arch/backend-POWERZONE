package com.powerzone.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.powerzone.model.TrainerAssignment;

public interface TrainerAssignmentRepository
        extends JpaRepository<TrainerAssignment, Long> {

    List<TrainerAssignment> findByTrainerId(Long trainerId);

    List<TrainerAssignment> findByUserId(Long userId);

}