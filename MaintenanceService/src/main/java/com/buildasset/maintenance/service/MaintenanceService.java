
package com.buildasset.maintenance.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.buildasset.maintenance.entity.Maintenance;
import com.buildasset.maintenance.repository.MaintenanceRepository;

@Service
public class MaintenanceService {

    private final MaintenanceRepository repository;

    public MaintenanceService(MaintenanceRepository repository) {
        this.repository = repository;
    }

    // Create maintenance record
    public Maintenance saveMaintenance(Maintenance maintenance) {

        if (maintenance.getEquipmentId() == null ||
                maintenance.getEquipmentId() <= 0) {
            throw new IllegalArgumentException(
                    "Valid Equipment ID is required");
        }

        if (maintenance.getMaintenanceType() == null ||
                maintenance.getMaintenanceType().isBlank()) {
            throw new IllegalArgumentException(
                    "Maintenance type is required");
        }

        if (maintenance.getScheduledDate() == null) {
            throw new IllegalArgumentException(
                    "Scheduled date is required");
        }

        if (maintenance.getScheduledDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Scheduled date cannot be in the past");
        }

        if (maintenance.getStatus() == null ||
                maintenance.getStatus().isBlank()) {
            maintenance.setStatus("PENDING");
        }

        return repository.save(maintenance);
    }

    // Get all maintenance records
    public List<Maintenance> getAllMaintenance() {
        return repository.findAll();
    }

    // Get maintenance record by ID
    public Maintenance getMaintenanceById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update maintenance record
    public Maintenance updateMaintenance(
            Long id, Maintenance maintenance) {

        Maintenance existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        if (maintenance.getEquipmentId() == null ||
                maintenance.getEquipmentId() <= 0) {
            throw new IllegalArgumentException(
                    "Valid Equipment ID is required");
        }

        if (maintenance.getMaintenanceType() == null ||
                maintenance.getMaintenanceType().isBlank()) {
            throw new IllegalArgumentException(
                    "Maintenance type is required");
        }

        if (maintenance.getScheduledDate() == null) {
            throw new IllegalArgumentException(
                    "Scheduled date is required");
        }

        if (maintenance.getScheduledDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Scheduled date cannot be in the past");
        }

        existing.setEquipmentId(maintenance.getEquipmentId());
        existing.setMaintenanceType(maintenance.getMaintenanceType());
        existing.setScheduledDate(maintenance.getScheduledDate());
        existing.setCompletedDate(maintenance.getCompletedDate());
        existing.setDescription(maintenance.getDescription());
        existing.setTechnicianName(maintenance.getTechnicianName());

        if (maintenance.getStatus() != null) {
            existing.setStatus(maintenance.getStatus());
        }

        return repository.save(existing);
    }

    // Complete maintenance
    public Maintenance completeMaintenance(Long id) {

        Maintenance existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setStatus("COMPLETED");
        existing.setCompletedDate(LocalDate.now());

        return repository.save(existing);
    }

    // Delete maintenance record
    public boolean deleteMaintenance(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
