package com.anshul.smartClinic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anshul.smartClinic.model.Invoice;
import com.anshul.smartClinic.service.InvoiceService;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {
    @Autowired private InvoiceService service;

    @PostMapping
    public Invoice create(@RequestBody Invoice invoice) {
        return service.save(invoice);
    }

    @GetMapping("/patient/{id}")
    public List<Invoice> getByPatient(@PathVariable Long id) {
        return service.getByPatient(id);
    }
}
