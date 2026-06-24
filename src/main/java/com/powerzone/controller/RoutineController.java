package com.powerzone.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.powerzone.dto.request.RoutineRequest;
import com.powerzone.dto.response.RoutineExerciseResponse;
import com.powerzone.dto.response.RoutineResponse;
import com.powerzone.exception.ResourceNotFoundException;
import com.powerzone.model.Exercise;
import com.powerzone.model.Routine;
import com.powerzone.model.RoutineExercise;
import com.powerzone.model.User;
import com.powerzone.security.SecurityUser;
import com.powerzone.service.ExerciseService;
import com.powerzone.service.RoutineService;
import com.powerzone.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/routines")
public class RoutineController {

    private final RoutineService routineService;
    private final UserService userService;
    private final ExerciseService exerciseService;

    public RoutineController(RoutineService routineService,
            UserService userService,
            ExerciseService exerciseService) {
        this.routineService = routineService;
        this.userService = userService;
        this.exerciseService = exerciseService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR')")
    public ResponseEntity<List<RoutineResponse>> findAll() {
        List<RoutineResponse> routines = routineService.findAll()
                .stream()
                .map(RoutineResponse::fromEntity)
                .toList();
        return ResponseEntity.ok(routines);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USUARIO')")
    public ResponseEntity<List<RoutineResponse>> findMyRoutines(
            @AuthenticationPrincipal SecurityUser securityUser) {
        List<RoutineResponse> routines = routineService
                .findByUserId(securityUser.getId())
                .stream()
                .map(r -> {
                    RoutineResponse rr = RoutineResponse.fromEntity(r);
                    rr.setExercises(r.getRoutineExercises().stream()
                            .map(RoutineExerciseResponse::fromEntity)
                            .toList());
                    return rr;
                })
                .toList();
        return ResponseEntity.ok(routines);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR')")
    public ResponseEntity<RoutineResponse> findById(
            @PathVariable Long id) {
        Routine routine = routineService.findById(id);
        RoutineResponse response = RoutineResponse.fromEntity(routine);
        response.setExercises(routine.getRoutineExercises().stream()
                .map(RoutineExerciseResponse::fromEntity)
                .toList());
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR')")
    public ResponseEntity<RoutineResponse> create(
            @Valid @RequestBody RoutineRequest request,
            @AuthenticationPrincipal SecurityUser securityUser) {
        User user = userService.findById(securityUser.getId());

        Routine routine = new Routine();
        routine.setName(request.getName());
        routine.setDescription(request.getDescription());
        routine.setDurationWeeks(request.getDurationWeeks());
        routine.setUser(user);

        if (request.getExercises() != null) {
            for (RoutineRequest.RoutineExerciseItem item
                    : request.getExercises()) {
                Exercise exercise = exerciseService
                        .findById(item.getExerciseId());
                RoutineExercise re = new RoutineExercise();
                re.setRoutine(routine);
                re.setExercise(exercise);
                re.setSets(item.getSets());
                re.setRepetitions(item.getRepetitions());
                routine.getRoutineExercises().add(re);
            }
        }

        Routine saved = routineService.save(routine);
        RoutineResponse response = RoutineResponse.fromEntity(saved);
        response.setExercises(saved.getRoutineExercises().stream()
                .map(RoutineExerciseResponse::fromEntity)
                .toList());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR')")
    public ResponseEntity<RoutineResponse> update(@PathVariable Long id,
            @Valid @RequestBody RoutineRequest request) {
        Routine existing = routineService.findById(id);
        existing.setName(request.getName());
        existing.setDescription(request.getDescription());
        existing.setDurationWeeks(request.getDurationWeeks());

        existing.getRoutineExercises().clear();
        if (request.getExercises() != null) {
            for (RoutineRequest.RoutineExerciseItem item
                    : request.getExercises()) {
                Exercise exercise = exerciseService
                        .findById(item.getExerciseId());
                RoutineExercise re = new RoutineExercise();
                re.setRoutine(existing);
                re.setExercise(exercise);
                re.setSets(item.getSets());
                re.setRepetitions(item.getRepetitions());
                existing.getRoutineExercises().add(re);
            }
        }

        Routine saved = routineService.save(existing);
        RoutineResponse response = RoutineResponse.fromEntity(saved);
        response.setExercises(saved.getRoutineExercises().stream()
                .map(RoutineExerciseResponse::fromEntity)
                .toList());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        routineService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
