package com.anshul.smartClinic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anshul.smartClinic.model.Appointment;
import com.anshul.smartClinic.repository.AppointmentRepository;

@Service
public class AppointmentService {
    @Autowired private AppointmentRepository appointmentRepo;

    public Appointment book(Appointment appointment) {
        return appointmentRepo.save(appointment);
    }

    public List<Appointment> getAll() {
        return appointmentRepo.findAll();
    }

    public List<Appointment> getByDoctor(String doctorName) {
        return appointmentRepo.findByDoctorName(doctorName);
    }

    public List<Appointment> getByPatient(Long patientId) {
        return appointmentRepo.findByPatientId(patientId);
    }
}
