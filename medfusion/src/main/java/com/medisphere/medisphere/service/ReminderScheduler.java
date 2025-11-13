package com.medisphere.medisphere.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReminderScheduler {
    private final ReminderService reminderService;
    public ReminderScheduler(ReminderService s){this.reminderService=s;}
    // run every hour
    @Scheduled(fixedRate = 1000 * 60 * 60)
    public void run(){
        reminderService.createRemindersForUpcomingAppointments();
    }
}

