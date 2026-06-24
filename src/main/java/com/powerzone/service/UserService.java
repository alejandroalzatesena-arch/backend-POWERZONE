package com.powerzone.service;

import java.util.List;

import com.powerzone.model.User;

public interface UserService {

    List<User> findAll();

    User findById(Long id);

    User findByEmail(String email);

    User save(User user);

    User update(Long id, User user);

    void delete(Long id);
}