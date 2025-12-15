package com.saas.reminder_saas.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.stereotype.Service;

import com.saas.reminder_saas.entity.Appointment;
import com.saas.reminder_saas.entity.Business;
import com.saas.reminder_saas.entity.Customer;
import com.saas.reminder_saas.entity.Reminder;
import com.saas.reminder_saas.repository.AppointmentRepository;
import com.saas.reminder_saas.repository.BusinessRepository;
import com.saas.reminder_saas.repository.CustomerRepository;
import com.saas.reminder_saas.repository.ReminderRepository;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepo;
    private final CustomerRepository customerRepo;
    private final BusinessRepository businessRepo;
    private final ReminderRepository reminderRepo;

    public AppointmentService(
            AppointmentRepository appointmentRepo,
            CustomerRepository customerRepo,
            BusinessRepository businessRepo,
            ReminderRepository reminderRepo
    ) {
        this.appointmentRepo = appointmentRepo;
        this.customerRepo = customerRepo;
        this.businessRepo = businessRepo;
        this.reminderRepo = reminderRepo;
    }

    public Appointment create(Appointment a) {

        // 1️⃣ Save appointment
        a.setStatus("SCHEDULED");
        Appointment saved = appointmentRepo.save(a);

        // 2️⃣ Fetch customer
        Customer customer =
                customerRepo.findById(saved.getCustomerId()).orElseThrow();

        // 3️⃣ Fetch business (clinic)
        Business business =
                businessRepo.findById(saved.getBusinessId()).orElseThrow();

        // 4️⃣ Build reminder message
        String message =
                "Hello " + customer.getName() +
                ", this is a reminder for your appointment tomorrow at " +
                saved.getAppointmentTime() +
                ". – " + business.getName();

        // 5️⃣ Generate WhatsApp click-to-chat link
        String encodedMessage =
                URLEncoder.encode(message, StandardCharsets.UTF_8);

        String whatsappLink =
                "https://wa.me/" +
                customer.getPhone() +
                "?text=" +
                encodedMessage;

        // 6️⃣ Create reminder
        Reminder r = new Reminder();
        r.setBusinessId(saved.getBusinessId());
        r.setAppointmentId(saved.getId());
        r.setPhone(customer.getPhone());
        r.setMessage(message);
        r.setWhatsappLink(whatsappLink);
        r.setScheduledTime(
                saved.getAppointmentDate()
                 .minusDays(1)
                 .atTime(9, 0)
        );
        r.setSent(false);

        // 7️⃣ Save reminder
        reminderRepo.save(r);

        return saved;
    }
}
