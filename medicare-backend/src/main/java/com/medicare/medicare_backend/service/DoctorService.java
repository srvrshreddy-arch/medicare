package com.medicare.medicare_backend.service;

import com.medicare.medicare_backend.entity.Doctor;
import com.medicare.medicare_backend.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> authenticateDoctor(String email, String password) {
        if (email == null || password == null) {
            return Optional.empty();
        }
        return doctorRepository.findByEmail(email.trim())
                .filter(doc -> doc.getPassword().equals(password));
    }
}
