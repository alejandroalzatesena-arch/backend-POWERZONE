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

import com.powerzone.dto.request.ProgressHistoryRequest;
import com.powerzone.dto.response.ProgressHistoryResponse;
import com.powerzone.model.ProgressHistory;
import com.powerzone.model.User;
import com.powerzone.security.SecurityUser;
import com.powerzone.service.ProgressHistoryService;
import com.powerzone.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/progress")
public class ProgressHistoryController {

    private final ProgressHistoryService progressHistoryService;
    private final UserService userService;

    public ProgressHistoryController(
            ProgressHistoryService progressHistoryService,
            UserService userService) {
        this.progressHistoryService = progressHistoryService;
        this.userService = userService;
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USUARIO')")
    public ResponseEntity<List<ProgressHistoryResponse>> findMyProgress(
            @AuthenticationPrincipal SecurityUser securityUser) {
        List<ProgressHistoryResponse> list = progressHistoryService
                .findByUserId(securityUser.getId())
                .stream()
                .map(ProgressHistoryResponse::fromEntity)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ENTRENADOR')")
    public ResponseEntity<List<ProgressHistoryResponse>> findByUser(
            @PathVariable Long userId) {
        List<ProgressHistoryResponse> list = progressHistoryService
                .findByUserId(userId)
                .stream()
                .map(ProgressHistoryResponse::fromEntity)
                .toList();
        return ResponseEntity.ok(list);
    }

    @PostMapping
    @PreAuthorize("hasRole('USUARIO')")
    public ResponseEntity<ProgressHistoryResponse> create(
            @Valid @RequestBody ProgressHistoryRequest request,
            @AuthenticationPrincipal SecurityUser securityUser) {
        User user = userService.findById(securityUser.getId());

        ProgressHistory ph = new ProgressHistory();
        ph.setWeight(request.getWeight());
        ph.setBodyFat(request.getBodyFat());
        ph.setNotes(request.getNotes());
        ph.setProgressDate(request.getProgressDate() != null
                ? request.getProgressDate()
                : java.time.LocalDate.now());
        ph.setUser(user);

        ProgressHistory saved = progressHistoryService.save(ph);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ProgressHistoryResponse.fromEntity(saved));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USUARIO')")
    public ResponseEntity<ProgressHistoryResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ProgressHistoryRequest request,
            @AuthenticationPrincipal SecurityUser securityUser) {
        ProgressHistory existing = progressHistoryService.findById(id);

        if (!existing.getUser().getId()
                .equals(securityUser.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        existing.setWeight(request.getWeight());
        existing.setBodyFat(request.getBodyFat());
        existing.setNotes(request.getNotes());
        existing.setProgressDate(request.getProgressDate() != null
                ? request.getProgressDate()
                : existing.getProgressDate());

        ProgressHistory updated = progressHistoryService
                .update(id, existing);
        return ResponseEntity.ok(
                ProgressHistoryResponse.fromEntity(updated));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USUARIO')")
    public ResponseEntity<Void> delete(@PathVariable Long id,
            @AuthenticationPrincipal SecurityUser securityUser) {
        ProgressHistory existing = progressHistoryService.findById(id);

        boolean isOwner = existing.getUser().getId()
                .equals(securityUser.getId());
        boolean isAdmin = securityUser.getAuthorities().stream()
                .anyMatch(g -> g.getAuthority().equals("ROLE_ADMIN"));

        if (!isOwner && !isAdmin) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        progressHistoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
