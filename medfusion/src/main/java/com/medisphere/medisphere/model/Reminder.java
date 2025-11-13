package com.medisphere.medisphere.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reminders")
public class Reminder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String message;
    private LocalDateTime reminderTime;
    private boolean completed;
    @Column(name="patient_id")
    private Long patientId;

    // getters/setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getMessage(){return message;} public void setMessage(String m){this.message=m;}
    public LocalDateTime getReminderTime(){return reminderTime;} public void setReminderTime(LocalDateTime t){this.reminderTime=t;}
    public boolean isCompleted(){return completed;} public void setCompleted(boolean c){this.completed=c;}
    public Long getPatientId(){return patientId;} public void setPatientId(Long p){this.patientId=p;}
}
