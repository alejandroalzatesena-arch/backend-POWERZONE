package com.powerzone.service;

import java.util.List;

import com.powerzone.model.ProgressHistory;

public interface ProgressHistoryService {

    List<ProgressHistory> findByUserId(Long userId);

    ProgressHistory findById(Long id);

    ProgressHistory save(ProgressHistory progressHistory);

    ProgressHistory update(Long id, ProgressHistory progressHistory);

    void delete(Long id);
}
