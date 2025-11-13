package com.medisphere.medisphere.controller;

import com.medisphere.medisphere.model.Reminder;
import com.medisphere.medisphere.repository.ReminderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reminders")
@CrossOrigin
public class ReminderController {

    private final ReminderRepository repo;

    public ReminderController(ReminderRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Reminder> all() {
        return repo.findAll();
    }

    // ✅ Mark a reminder as completed
    @PutMapping("/{id}/complete")
    public ResponseEntity<Reminder> markAsComplete(@PathVariable Long id) {
        return repo.findById(id)
                .map(reminder -> {
                    reminder.setCompleted(true);
                    repo.save(reminder);
                    return ResponseEntity.ok(reminder);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Optional: add new reminders
    @PostMapping
    public Reminder create(@RequestBody Reminder reminder) {
        return repo.save(reminder);
    }
}
