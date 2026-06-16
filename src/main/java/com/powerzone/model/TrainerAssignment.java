package com.powerzone.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "trainer_assignments")
public class TrainerAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate assignedDate;

    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private User trainer;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public TrainerAssignment() {
        this.assignedDate = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public User getTrainer() {
        return trainer;
    }

    public void setTrainer(User trainer) {
        this.trainer = trainer;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}