package com.buildasset.equipment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.buildasset.equipment.entity.Equipment;
import com.buildasset.equipment.repository.EquipmentRepository;

@Service
public class EquipmentService {

    private final EquipmentRepository repository;

    public EquipmentService(EquipmentRepository repository) {
        this.repository = repository;
    }

    public Equipment saveEquipment(Equipment equipment) {
        return repository.save(equipment);
    }

    public List<Equipment> getAllEquipment() {
        return repository.findAll();
    }

    public Equipment getEquipmentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Equipment updateEquipment(Long id, Equipment equipment) {
        Equipment existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setName(equipment.getName());
        existing.setType(equipment.getType());
        existing.setModel(equipment.getModel());
        existing.setRegistrationNumber(equipment.getRegistrationNumber());
        existing.setStatus(equipment.getStatus());
        existing.setDailyRate(equipment.getDailyRate());
        existing.setLocation(equipment.getLocation());

        return repository.save(existing);
    }

    public boolean deleteEquipment(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    public boolean isEquipmentAvailable(Long id) {
        Equipment equipment = repository.findById(id).orElse(null);

        return equipment != null
                && "AVAILABLE".equalsIgnoreCase(equipment.getStatus());
    }
}