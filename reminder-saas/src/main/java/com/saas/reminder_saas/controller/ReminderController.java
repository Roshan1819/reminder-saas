package com.saas.reminder_saas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saas.reminder_saas.entity.Reminder;
import com.saas.reminder_saas.repository.ReminderRepository;

@RestController
@RequestMapping("/api/reminders")
public class ReminderController {

    private final ReminderRepository reminderRepository;

    public ReminderController(ReminderRepository reminderRepository) {
        this.reminderRepository = reminderRepository;
    }

    // 1️⃣ Get all pending reminders for clinic
    @GetMapping("/pending")
    public List<Reminder> getPendingReminders() {
        return reminderRepository.findAll()
                .stream()
                .filter(r -> !r.isSent())
                .toList();
    }

    // 2️⃣ Mark reminder as sent (after clinic clicks WhatsApp send)
    @PutMapping("/{id}/sent")
    public void markAsSent(@PathVariable Long id) {
        Reminder reminder = reminderRepository.findById(id).orElseThrow();
        reminder.setSent(true);
        reminderRepository.save(reminder);
    }
}
