package com.powerzone.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.powerzone.exception.ResourceNotFoundException;
import com.powerzone.model.TrainerAssignment;
import com.powerzone.model.User;
import com.powerzone.repository.TrainerAssignmentRepository;
import com.powerzone.repository.UserRepository;
import com.powerzone.service.TrainerAssignmentService;

@Service
public class TrainerAssignmentServiceImpl
        implements TrainerAssignmentService {

    private final TrainerAssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    public TrainerAssignmentServiceImpl(
            TrainerAssignmentRepository assignmentRepository,
            UserRepository userRepository) {
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrainerAssignment> findAll() {
        return assignmentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrainerAssignment> findByTrainerId(Long trainerId) {
        return assignmentRepository.findByTrainerId(trainerId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrainerAssignment> findByUserId(Long userId) {
        return assignmentRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public TrainerAssignment findById(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Asignación no encontrada con id: " + id));
    }

    @Override
    @Transactional
    public TrainerAssignment save(TrainerAssignment assignment) {
        User trainer = userRepository.findById(
                assignment.getTrainer().getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Entrenador no encontrado con id: "
                                + assignment.getTrainer().getId()));
        User user = userRepository.findById(
                assignment.getUser().getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con id: "
                                + assignment.getUser().getId()));
        assignment.setTrainer(trainer);
        assignment.setUser(user);
        return assignmentRepository.save(assignment);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!assignmentRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Asignación no encontrada con id: " + id);
        }
        assignmentRepository.deleteById(id);
    }
}
