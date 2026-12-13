package com.medicare.medicare_backend.controller;

import com.medicare.medicare_backend.entity.Appointment;
import com.medicare.medicare_backend.repository.AppointmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;

    public AppointmentController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAllByOrderByIdDesc();
    }

    @PostMapping
    public ResponseEntity<?> bookAppointment(@RequestBody Appointment appointment) {
        boolean alreadyBooked = appointmentRepository.existsByDoctorNameAndDateAndTime(
                appointment.getDoctorName(),
                appointment.getDate(),
                appointment.getTime()
        );

        if (alreadyBooked) {
            return ResponseEntity.badRequest().body(Map.of("message", "This slot is already booked!"));
        }

        if (appointment.getProblem() == null || appointment.getProblem().trim().isEmpty()) {
            appointment.setProblem("General Consultation");
        } else {
            appointment.setProblem(appointment.getProblem().trim());
        }

        appointment.setStatus("Confirmed");
        Appointment saved = appointmentRepository.save(appointment);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<?> markCompleted(@PathVariable Long id,
                                           @RequestBody(required = false) Map<String, String> body) {
        return appointmentRepository.findById(id)
                .map(appt -> {
                    appt.setStatus("Completed");
                    if (body != null && body.get("prescription") != null && !body.get("prescription").trim().isEmpty()) {
                        appt.setPrescription(body.get("prescription").trim());
                    } else {
                        appt.setPrescription("Consultation completed. Follow general care advice.");
                    }
                    return ResponseEntity.ok(appointmentRepository.save(appt));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelAppointment(@PathVariable Long id) {
        if (!appointmentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        appointmentRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Appointment cancelled"));
    }
}
