package com.saas.reminder_saas;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class ReminderSaasApplication {
public static void main(String[] args) {
SpringApplication.run(ReminderSaasApplication.class, args);
}
}