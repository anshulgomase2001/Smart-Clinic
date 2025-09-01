package com.anshul.smartClinic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anshul.smartClinic.model.Appointment;
import com.anshul.smartClinic.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    @Autowired private AppointmentService service;

    @PostMapping
    public Appointment book(@RequestBody Appointment appointment) {
        return service.book(appointment);
    }

    @GetMapping
    public List<Appointment> list() {
        return service.getAll();
    }
}
