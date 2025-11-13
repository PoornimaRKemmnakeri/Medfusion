package com.medisphere.medisphere.service;

import com.medisphere.medisphere.model.Appointment;
import com.medisphere.medisphere.model.Reminder;
import com.medisphere.medisphere.repository.AppointmentRepository;
import com.medisphere.medisphere.repository.ReminderRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReminderService {

    private final AppointmentRepository appointmentRepo;
    private final ReminderRepository reminderRepo;

    public ReminderService(AppointmentRepository appointmentRepo, ReminderRepository reminderRepo) {
        this.appointmentRepo = appointmentRepo;
        this.reminderRepo = reminderRepo;
    }

    // create reminders for appointments within 30 days that don't already have reminders
    public void createRemindersForUpcomingAppointments() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime in30Days = now.plusDays(30);

        List<Appointment> appointments = appointmentRepo.findAll();

        for (Appointment a : appointments) {
            if (a.getDate() != null && !a.getDate().isBefore(now) && a.getDate().isBefore(in30Days)) {

                // create reminder message
                String msg = "Upcoming appointment on " + a.getDate().toLocalDate();

                // create reminder
                Reminder r = new Reminder();
                r.setMessage(msg);
                r.setReminderTime(now); // could also be set to a day before appointment
                r.setCompleted(false);
                r.setPatientId(a.getPatientId());

                reminderRepo.save(r);

                System.out.println("Reminder created for patient " + a.getPatientId() + " message: " + msg);
            }
        }
    }
}
