package com.medicare.medicare_backend.config;

import com.medicare.medicare_backend.entity.Doctor;
import com.medicare.medicare_backend.entity.DoctorSlot;
import com.medicare.medicare_backend.entity.User;
import com.medicare.medicare_backend.repository.DoctorRepository;
import com.medicare.medicare_backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDatabase(DoctorRepository doctorRepository, UserRepository userRepository) {
        return args -> {
            if (!userRepository.existsByEmailIgnoreCase("admin@medicare.com")) {
                userRepository.save(new User(
                    "Hospital Administrator",
                    "admin@medicare.com",
                    "admin123",
                    "ADMIN",
                    null
                ));
            }

            if (doctorRepository.count() == 0) {
                List<Doctor> doctors = List.of(
                    createDoctor("Dr. Ananya Sharma", "ananya@medicare.com", "doc123", 1L, "Cardiology",
                        "MD, DM (Cardiology)", 12, 800, "Senior heart specialist with 12 years of experience.",
                        new String[][]{{"09:30","10:00"}, {"10:00","10:30"}, {"11:00","11:30"}, {"14:00","14:30"}, {"16:30","17:00"}}),

                    createDoctor("Dr. Rohan Verma", "rohan@medicare.com", "doc123", 3L, "Orthopedics",
                        "MS (Orthopedics)", 9, 600, "Specialist in joint pain and sports injuries.",
                        new String[][]{{"10:00","10:30"}, {"11:30","12:00"}, {"14:00","14:30"}, {"15:00","15:30"}, {"17:00","17:30"}}),

                    createDoctor("Dr. Meera Nair", "meera@medicare.com", "doc123", 2L, "Dermatology",
                        "MD (Dermatology)", 8, 550, "Expert in clinical dermatology, acne treatment, and skin care.",
                        new String[][]{{"09:30","10:00"}, {"10:30","11:00"}, {"11:30","12:00"}, {"14:30","15:00"}, {"16:00","16:30"}}),

                    createDoctor("Dr. Karthik Reddy", "karthik@medicare.com", "doc123", 4L, "Pediatrics",
                        "MD (Pediatrics)", 11, 500, "Dedicated child specialist focusing on infant nutrition and vaccinations.",
                        new String[][]{{"09:30","10:00"}, {"10:30","11:00"}, {"12:00","12:30"}, {"15:00","15:30"}, {"16:00","16:30"}}),

                    createDoctor("Dr. Vikram Malhotra", "vikram@medicare.com", "doc123", 1L, "Cardiology",
                        "MD, DNB (Cardiology)", 15, 950, "Interventional cardiologist specializing in preventive heart health.",
                        new String[][]{{"10:00","10:30"}, {"12:00","12:30"}, {"14:00","14:30"}, {"16:00","16:30"}, {"17:00","17:30"}}),

                    createDoctor("Dr. Priya Deshmukh", "priya@medicare.com", "doc123", 2L, "Dermatology",
                        "MBBS, DDVL", 7, 500, "Focuses on hair restoration, allergies, and laser skin therapies.",
                        new String[][]{{"10:00","10:30"}, {"11:30","12:00"}, {"13:00","13:30"}, {"15:30","16:00"}, {"17:30","18:00"}}),

                    createDoctor("Dr. Arjun Menon", "arjun@medicare.com", "doc123", 3L, "Orthopedics",
                        "MS, MCh (Ortho)", 14, 750, "Senior spine and joint replacement surgeon with 14 years of practice.",
                        new String[][]{{"10:00","10:30"}, {"11:00","11:30"}, {"14:30","15:00"}, {"16:00","16:30"}, {"17:30","18:00"}}),

                    createDoctor("Dr. Sneha Kulkarni", "sneha@medicare.com", "doc123", 4L, "Pediatrics",
                        "MD, DCH", 6, 450, "Friendly pediatrician experienced in newborn care and childhood allergies.",
                        new String[][]{{"09:30","10:00"}, {"11:00","11:30"}, {"13:00","13:30"}, {"15:30","16:00"}, {"17:30","18:00"}}),

                    createDoctor("Dr. Siddharth Rao", "siddharth@medicare.com", "doc123", 1L, "Cardiology",
                        "MD, DM (Cardiology)", 10, 850, "Specialist in echocardiography, arrhythmia, and hypertension management.",
                        new String[][]{{"09:00","09:30"}, {"11:00","11:30"}, {"13:30","14:00"}, {"15:00","15:30"}, {"16:30","17:00"}}),

                    createDoctor("Dr. Kavita Joshi", "kavita@medicare.com", "doc123", 3L, "Orthopedics",
                        "DNB (Orthopedics)", 8, 650, "Focuses on fracture recovery, arthritis care, and physiotherapy guidance.",
                        new String[][]{{"10:30","11:00"}, {"12:30","13:00"}, {"14:30","15:00"}, {"16:30","17:00"}, {"18:00","18:30"}})
                );

                doctorRepository.saveAll(doctors);

                for (Doctor doc : doctors) {
                    if (!userRepository.existsByEmailIgnoreCase(doc.getEmail())) {
                        userRepository.save(new User(
                            doc.getFullName(),
                            doc.getEmail(),
                            doc.getPassword(),
                            "DOCTOR",
                            doc.getSpecialization()
                        ));
                    }
                }
            }
        };
    }

    private Doctor createDoctor(String name, String email, String pass, Long deptId, String spec,
                                String qual, int exp, double fee, String bio, String[][] slotTimes) {
        Doctor doc = new Doctor();
        doc.setFullName(name);
        doc.setEmail(email);
        doc.setPassword(pass);
        doc.setDepartmentId(deptId);
        doc.setSpecialization(spec);
        doc.setQualification(qual);
        doc.setExperienceYears(exp);
        doc.setConsultationFee(fee);
        doc.setBio(bio);

        for (String[] pair : slotTimes) {
            doc.getSlots().add(new DoctorSlot("2026-12-15", pair[0], pair[1], doc));
        }
        return doc;
    }
}