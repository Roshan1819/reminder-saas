package com.saas.reminder_saas;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.saas.reminder_saas.entity.Appointment;
import com.saas.reminder_saas.entity.Business;
import com.saas.reminder_saas.entity.Customer;
import com.saas.reminder_saas.repository.AppointmentRepository;
import com.saas.reminder_saas.repository.BusinessRepository;
import com.saas.reminder_saas.repository.CustomerRepository;
import com.saas.reminder_saas.repository.ReminderRepository;
import com.saas.reminder_saas.service.AppointmentService;

@SpringBootTest
//@Transactional
class ReminderSaasApplicationTests {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private BusinessRepository businessRepository;

    @Autowired
    private ReminderRepository reminderRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Test
    void contextLoads() {
        // basic sanity test
    }

    @Test
    void shouldCreateReminderWhenAppointmentIsCreated() {
        // ensure clean DB for test
        reminderRepository.deleteAll();
        appointmentRepository.deleteAll();
        customerRepository.deleteAll();
        businessRepository.deleteAll();

        // GIVEN: business and customer exist
        Business business = new Business();
        business.setName("Test Clinic");
        business = businessRepository.save(business);

        Customer customer = new Customer();
        customer.setBusinessId(business.getId());
        customer.setName("Test Patient");
        customer.setPhone("9999999999");
        customer = customerRepository.save(customer);

        // WHEN: appointment is created
        Appointment appointment = new Appointment();
        appointment.setBusinessId(business.getId());
        appointment.setCustomerId(customer.getId());
        appointment.setAppointmentDate(LocalDate.now().plusDays(1));
        appointment.setAppointmentTime(LocalTime.of(10, 30));

        appointmentService.create(appointment);

        // THEN: reminder should be created
        var reminders = reminderRepository.findAll();

        assertThat(reminders).hasSize(1);
        assertThat(reminders.get(0).getPhone()).isEqualTo("9999999999");
        assertThat(reminders.get(0).isSent()).isFalse();
    }

    @Test
    void shouldGenerateWhatsappLinkForPatient() {
        // ensure clean DB for test
        reminderRepository.deleteAll();
        appointmentRepository.deleteAll();
        customerRepository.deleteAll();
        businessRepository.deleteAll();


        // GIVEN: patient with your WhatsApp number
        String patientWhatsapp = "918208983557";

        // create clinic
        Business business = new Business();
        business.setName("Test Clinic");
        business.setWhatsappNumber("918208983557");
        business = businessRepository.save(business);

        Customer customer = new Customer();
        customer.setBusinessId(business.getId());
        customer.setName("Roshan");
        customer.setPhone(patientWhatsapp);
        customer = customerRepository.save(customer);

        // WHEN: appointment is created
        Appointment appointment = new Appointment();
        appointment.setBusinessId(business.getId());
        appointment.setCustomerId(customer.getId());
        appointment.setAppointmentDate(LocalDate.now().plusDays(1));
        appointment.setAppointmentTime(LocalTime.of(11, 0));

        appointmentService.create(appointment);

        // THEN: reminder + WhatsApp link should be created
        var reminders = reminderRepository.findAll();

        assertThat(reminders).hasSize(1);

        var reminder = reminders.get(0);

        // phone check
        assertThat(reminder.getPhone()).isEqualTo(patientWhatsapp);

        // whatsapp link should exist
        assertThat(reminder.getWhatsappLink()).isNotNull();

        // whatsapp link should contain phone number
        assertThat(reminder.getWhatsappLink())
                .contains("https://wa.me/" + patientWhatsapp);

        // whatsapp link should contain encoded message text
        assertThat(reminder.getWhatsappLink())
                .contains("text=");

        // reminder should NOT be auto-sent
        assertThat(reminder.isSent()).isFalse();

        // Optional: print link for manual click testing
        System.out.println("WhatsApp Test Link:");
        System.out.println(reminder.getWhatsappLink());
    }
}
