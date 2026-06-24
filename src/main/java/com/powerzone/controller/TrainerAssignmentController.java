package com.powerzone.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.powerzone.dto.request.TrainerAssignmentRequest;
import com.powerzone.dto.response.TrainerAssignmentResponse;
import com.powerzone.model.TrainerAssignment;
import com.powerzone.model.User;
import com.powerzone.service.TrainerAssignmentService;
import com.powerzone.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/assignments")
public class TrainerAssignmentController {

    private final TrainerAssignmentService assignmentService;
    private final UserService userService;

    public TrainerAssignmentController(
            TrainerAssignmentService assignmentService,
            UserService userService) {
        this.assignmentService = assignmentService;
        this.userService = userService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<TrainerAssignmentResponse>> findAll() {
        List<TrainerAssignmentResponse> list = assignmentService
                .findAll()
                .stream()
                .map(TrainerAssignmentResponse::fromEntity)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/trainer/{trainerId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR')")
    public ResponseEntity<List<TrainerAssignmentResponse>>
            findByTrainer(@PathVariable Long trainerId) {
        List<TrainerAssignmentResponse> list = assignmentService
                .findByTrainerId(trainerId)
                .stream()
                .map(TrainerAssignmentResponse::fromEntity)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR', 'USUARIO')")
    public ResponseEntity<List<TrainerAssignmentResponse>>
            findByUser(@PathVariable Long userId) {
        List<TrainerAssignmentResponse> list = assignmentService
                .findByUserId(userId)
                .stream()
                .map(TrainerAssignmentResponse::fromEntity)
                .toList();
        return ResponseEntity.ok(list);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TrainerAssignmentResponse> create(
            @Valid @RequestBody TrainerAssignmentRequest request) {
        User trainer = userService.findById(request.getTrainerId());
        User user = userService.findById(request.getUserId());

        TrainerAssignment assignment = new TrainerAssignment();
        assignment.setTrainer(trainer);
        assignment.setUser(user);

        TrainerAssignment saved = assignmentService.save(assignment);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(TrainerAssignmentResponse.fromEntity(saved));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        assignmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
