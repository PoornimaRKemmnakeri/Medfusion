package com.medisphere.medisphere.controller;

import com.medisphere.medisphere.model.Appointment;
import com.medisphere.medisphere.repository.AppointmentRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin
public class AppointmentController {

    private final AppointmentRepository repo;

    public AppointmentController(AppointmentRepository repo) {
        this.repo = repo;
    }

    // ✅ GET all appointments
    @GetMapping
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = repo.findAll();

        // For demonstration: set transient patientName/doctorName
        for (Appointment a : appointments) {
            a.setPatientName("Patient " + a.getPatientId()); // replace with actual DB query if you have Patient entity
            a.setDoctorName("Doctor " + a.getDoctorId());   // replace with actual DB query if you have Doctor entity
        }
        return appointments;
    }

    // ✅ POST create new appointment
    @PostMapping
    public Appointment createAppointment(@RequestBody Map<String, Object> body) {
        Appointment appointment = new Appointment();

        if (body.get("patientId") != null)
            appointment.setPatientId(Long.valueOf(body.get("patientId").toString()));

        if (body.get("doctorId") != null)
            appointment.setDoctorId(Long.valueOf(body.get("doctorId").toString()));

        appointment.setStatus("SCHEDULED");

        if (body.get("date") != null) {
            String dt = body.get("date").toString();
            appointment.setDate(LocalDateTime.parse(dt));
        }

        return repo.save(appointment);
    }

    // ✅ PUT update appointment
    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        Appointment appointment = repo.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));

        if (body.get("patientId") != null)
            appointment.setPatientId(Long.valueOf(body.get("patientId").toString()));

        if (body.get("doctorId") != null)
            appointment.setDoctorId(Long.valueOf(body.get("doctorId").toString()));

        if (body.get("date") != null)
            appointment.setDate(LocalDateTime.parse(body.get("date").toString()));

        if (body.get("status") != null)
            appointment.setStatus(body.get("status").toString());

        return repo.save(appointment);
    }

    // ✅ DELETE appointment
    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
