package com.anshul.smartClinic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anshul.smartClinic.model.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    List<Invoice> findByPatientId(Long patientId);
}
