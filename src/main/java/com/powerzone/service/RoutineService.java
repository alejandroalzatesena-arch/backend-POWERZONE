package com.powerzone.service;

import java.util.List;

import com.powerzone.model.Routine;

public interface RoutineService {

    List<Routine> findAll();

    List<Routine> findByUserId(Long userId);

    Routine findById(Long id);

    Routine save(Routine routine);

    Routine update(Long id, Routine routine);

    void delete(Long id);
}
