package com.buildasset.contractor.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.buildasset.contractor.entity.Contractor;
import com.buildasset.contractor.service.ContractorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/contractors")
public class ContractorController {

    private final ContractorService service;

    public ContractorController(ContractorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Contractor> createContractor(
            @Valid @RequestBody Contractor contractor) {

        return ResponseEntity.ok(service.saveContractor(contractor));
    }

    @GetMapping
    public ResponseEntity<List<Contractor>> getAllContractors() {

        return ResponseEntity.ok(service.getAllContractors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contractor> getContractorById(
            @PathVariable Long id) {

        Contractor contractor = service.getContractorById(id);

        if (contractor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(contractor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contractor> updateContractor(
            @PathVariable Long id,
            @Valid @RequestBody Contractor contractor) {

        Contractor updated = service.updateContractor(id, contractor);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContractor(
            @PathVariable Long id) {

        boolean deleted = service.deleteContractor(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Contractor deleted successfully");
    }
}