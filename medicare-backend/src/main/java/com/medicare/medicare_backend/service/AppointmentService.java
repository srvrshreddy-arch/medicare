package com.medicare.medicare_backend.service;

import com.medicare.medicare_backend.entity.Appointment;
import com.medicare.medicare_backend.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAllByOrderByIdDesc();
    }

    public Appointment bookAppointment(Appointment appointment) {
        boolean alreadyBooked = appointmentRepository.existsByDoctorNameAndDateAndTime(
                appointment.getDoctorName(),
                appointment.getDate(),
                appointment.getTime()
        );

        if (alreadyBooked) {
            throw new IllegalStateException("This slot is already booked!");
        }

        appointment.setStatus("CONFIRMED");
        return appointmentRepository.save(appointment);
    }

    public Optional<Appointment> markCompleted(Long id) {
        return appointmentRepository.findById(id).map(appt -> {
            appt.setStatus("COMPLETED");
            return appointmentRepository.save(appt);
        });
    }

    public boolean cancelAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            return false;
        }
        appointmentRepository.deleteById(id);
        return true;
    }
}
