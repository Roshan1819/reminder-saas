package com.saas.reminder_saas.repository;

import com.saas.reminder_saas.entity.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {

    @Query("""
        SELECT r FROM Reminder r
        WHERE r.sent = false
        AND r.scheduledTime <= :now
    """)
    List<Reminder> findPending(@Param("now") LocalDateTime now);
}
