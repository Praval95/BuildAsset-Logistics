
package com.buildasset.rental.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.buildasset.rental.entity.Rental;
import com.buildasset.rental.service.RentalService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    private final RentalService service;

    public RentalController(RentalService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> createRental(
            @Valid @RequestBody Rental rental,
            @RequestParam Double dailyRate) {

        try {
            return ResponseEntity.ok(
                    service.saveRental(rental, dailyRate));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Rental>> getAllRentals() {
        return ResponseEntity.ok(service.getAllRentals());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rental> getRentalById(@PathVariable Long id) {
        Rental rental = service.getRentalById(id);

        if (rental == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(rental);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRental(
            @PathVariable Long id,
            @Valid @RequestBody Rental rental,
            @RequestParam Double dailyRate) {

        try {
            Rental updated = service.updateRental(id, rental, dailyRate);

            if (updated == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(updated);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRental(@PathVariable Long id) {
        boolean deleted = service.deleteRental(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Rental deleted successfully");
    }
}
