package com.medicare.medicare_backend.service;

import com.medicare.medicare_backend.entity.User;
import com.medicare.medicare_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerPatient(String fullName, String email, String password) {
        String cleanEmail = email.trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCase(cleanEmail)) {
            throw new IllegalStateException("An account with this email already exists in the database. Please sign in.");
        }
        User patient = new User(fullName.trim(), cleanEmail, password, "PATIENT", null);
        return userRepository.save(patient);
    }

    public Optional<User> login(String email, String password, String expectedRole) {
        if (email == null || password == null || expectedRole == null) {
            return Optional.empty();
        }
        return userRepository.findByEmailIgnoreCase(email.trim())
                .filter(u -> u.getPassword().equals(password))
                .filter(u -> u.getRole().equalsIgnoreCase(expectedRole.trim()));
    }
}