package com.buildasset.contractor.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.buildasset.contractor.entity.Contractor;
import com.buildasset.contractor.repository.ContractorRepository;

@Service
public class ContractorService {

    private final ContractorRepository repository;

    public ContractorService(ContractorRepository repository) {
        this.repository = repository;
    }

    public Contractor saveContractor(Contractor contractor) {
        return repository.save(contractor);
    }

    public List<Contractor> getAllContractors() {
        return repository.findAll();
    }

    public Contractor getContractorById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Contractor updateContractor(Long id, Contractor contractor) {
        Contractor existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setName(contractor.getName());
        existing.setEmail(contractor.getEmail());
        existing.setPhone(contractor.getPhone());
        existing.setCompanyName(contractor.getCompanyName());
        existing.setAddress(contractor.getAddress());
        existing.setActive(contractor.isActive());

        return repository.save(existing);
    }

    public boolean deleteContractor(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}