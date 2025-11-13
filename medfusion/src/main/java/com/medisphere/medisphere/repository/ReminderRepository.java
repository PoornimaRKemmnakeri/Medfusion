package com.medisphere.medisphere.repository;
import com.medisphere.medisphere.model.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
public interface ReminderRepository extends JpaRepository<Reminder,Long>{
    List<Reminder> findByReminderTimeBeforeAndCompleted(LocalDateTime time, boolean completed);
}
