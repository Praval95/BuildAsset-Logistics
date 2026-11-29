
package com.buildasset.maintenance.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.buildasset.maintenance.entity.Maintenance;
import com.buildasset.maintenance.service.MaintenanceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final MaintenanceService service;

    public MaintenanceController(MaintenanceService service) {
        this.service = service;
    }

    // CREATE MAINTENANCE
    @PostMapping
    public ResponseEntity<Maintenance> saveMaintenance(
            @Valid @RequestBody Maintenance maintenance) {

        return ResponseEntity.ok(service.saveMaintenance(maintenance));
    }

    // GET ALL MAINTENANCE RECORDS
    @GetMapping
    public ResponseEntity<List<Maintenance>> getAllMaintenance() {

        return ResponseEntity.ok(service.getAllMaintenance());
    }

    // GET MAINTENANCE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getMaintenanceById(
            @PathVariable Long id) {

        Maintenance maintenance = service.getMaintenanceById(id);

        if (maintenance == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(maintenance);
    }

    // UPDATE MAINTENANCE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateMaintenance(
            @PathVariable Long id,
            @Valid @RequestBody Maintenance maintenance) {

        Maintenance updated = service.updateMaintenance(id, maintenance);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    // MARK MAINTENANCE AS COMPLETED
    @PutMapping("/{id}/complete")
    public ResponseEntity<?> completeMaintenance(
            @PathVariable Long id) {

        Maintenance completed = service.completeMaintenance(id);

        if (completed == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(completed);
    }

    // DELETE MAINTENANCE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMaintenance(
            @PathVariable Long id) {

        boolean deleted = service.deleteMaintenance(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                "Maintenance record deleted successfully");
    }
}
