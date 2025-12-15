package com.saas.reminder_saas.scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.saas.reminder_saas.entity.Reminder;
import com.saas.reminder_saas.repository.ReminderRepository;

@Component
public class ReminderScheduler {

    private final ReminderRepository reminderRepo;

    public ReminderScheduler(ReminderRepository reminderRepo) {
        this.reminderRepo = reminderRepo;
    }

    @Scheduled(fixedRate = 900000) // every 15 minutes
    public void run() {

        List<Reminder> list =
                reminderRepo.findPending(LocalDateTime.now());

        for (Reminder r : list) {

            // DO NOT auto-send
            // Just log for visibility (optional)
            System.out.println(
                "Reminder ready for WhatsApp send: " +
                r.getWhatsappLink()
            );

            // ❌ DO NOT mark sent here
            // sent=true only when clinic clicks send
        }
    }
}
