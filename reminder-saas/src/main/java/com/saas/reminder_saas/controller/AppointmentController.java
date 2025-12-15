package com.saas.reminder_saas.controller;

import org.springframework.web.bind.annotation.*;
import com.saas.reminder_saas.entity.Appointment;
import com.saas.reminder_saas.service.AppointmentService;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public Appointment create(@RequestBody Appointment a) {
        return service.create(a);
    }
}