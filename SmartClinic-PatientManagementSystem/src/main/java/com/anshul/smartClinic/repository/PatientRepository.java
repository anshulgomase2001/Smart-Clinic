package com.anshul.smartClinic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anshul.smartClinic.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByNameContainingIgnoreCase(String name);
}
