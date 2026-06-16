package com.powerzone.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.powerzone.model.ProgressHistory;

public interface ProgressHistoryRepository
        extends JpaRepository<ProgressHistory, Long> {

    List<ProgressHistory> findByUserId(Long userId);

}