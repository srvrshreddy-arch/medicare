package com.medicare.medicare_backend.repository;
import com.medicare.medicare_backend.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findAllByOrderByIdDesc();
    boolean existsByDoctorNameAndDateAndTime(String doctorName, String date, String time);
}

