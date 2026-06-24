package com.powerzone.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.powerzone.model.Role;
import com.powerzone.model.User;
import com.powerzone.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@powerzone.com")) {
            User admin = new User();
            admin.setFullName("Admin PowerZone");
            admin.setEmail("admin@powerzone.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);
            userRepository.save(admin);
        }

        if (!userRepository.existsByEmail("entrenador@powerzone.com")) {
            User trainer = new User();
            trainer.setFullName("Carlos Entrenador");
            trainer.setEmail("entrenador@powerzone.com");
            trainer.setPassword(passwordEncoder.encode("entrenador123"));
            trainer.setRole(Role.ENTRENADOR);
            trainer.setEnabled(true);
            userRepository.save(trainer);
        }

        if (!userRepository.existsByEmail("usuario@powerzone.com")) {
            User usuario = new User();
            usuario.setFullName("Maria Usuario");
            usuario.setEmail("usuario@powerzone.com");
            usuario.setPassword(passwordEncoder.encode("usuario123"));
            usuario.setRole(Role.USUARIO);
            usuario.setEnabled(true);
            userRepository.save(usuario);
        }
    }
}
