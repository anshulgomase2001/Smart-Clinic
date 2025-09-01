package com.anshul.smartClinic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anshul.smartClinic.model.Invoice;
import com.anshul.smartClinic.repository.InvoiceRepository;

@Service
public class InvoiceService {
    @Autowired private InvoiceRepository invoiceRepo;

    public Invoice save(Invoice invoice) {
        return invoiceRepo.save(invoice);
    }

    public List<Invoice> getByPatient(Long patientId) {
        return invoiceRepo.findByPatientId(patientId);
    }

    public List<Invoice> getAll() {
        return invoiceRepo.findAll();
    }
}
