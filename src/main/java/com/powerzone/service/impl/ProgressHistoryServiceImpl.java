package com.powerzone.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.powerzone.exception.ResourceNotFoundException;
import com.powerzone.model.ProgressHistory;
import com.powerzone.repository.ProgressHistoryRepository;
import com.powerzone.service.ProgressHistoryService;

@Service
public class ProgressHistoryServiceImpl implements ProgressHistoryService {

    private final ProgressHistoryRepository progressHistoryRepository;

    public ProgressHistoryServiceImpl(
            ProgressHistoryRepository progressHistoryRepository) {
        this.progressHistoryRepository = progressHistoryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProgressHistory> findByUserId(Long userId) {
        return progressHistoryRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public ProgressHistory findById(Long id) {
        return progressHistoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Progreso no encontrado con id: " + id));
    }

    @Override
    @Transactional
    public ProgressHistory save(ProgressHistory progressHistory) {
        return progressHistoryRepository.save(progressHistory);
    }

    @Override
    @Transactional
    public ProgressHistory update(Long id,
            ProgressHistory progressHistory) {
        ProgressHistory existing = findById(id);
        existing.setWeight(progressHistory.getWeight());
        existing.setBodyFat(progressHistory.getBodyFat());
        existing.setNotes(progressHistory.getNotes());
        existing.setProgressDate(progressHistory.getProgressDate());
        return progressHistoryRepository.save(existing);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!progressHistoryRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Progreso no encontrado con id: " + id);
        }
        progressHistoryRepository.deleteById(id);
    }
}
