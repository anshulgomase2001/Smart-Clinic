package com.anshul.smartClinic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anshul.smartClinic.model.Patient;
import com.anshul.smartClinic.repository.PatientRepository;

@Service
public class PatientService {
    @Autowired private PatientRepository patientRepo;

    public List<Patient> getAll() {
        return patientRepo.findAll();
    }

    public Patient save(Patient patient) {
        return patientRepo.save(patient);
    }

    public void delete(Long id) {
        patientRepo.deleteById(id);
    }

    public List<Patient> searchByName(String name) {
        return patientRepo.findByNameContainingIgnoreCase(name);
    }
}
