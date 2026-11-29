
package com.buildasset.rental.service;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.buildasset.rental.entity.Rental;
import com.buildasset.rental.repository.RentalRepository;

@Service
public class RentalService {

    private final RentalRepository repository;
    private final EquipmentClient equipmentClient;
    private final PaymentClient paymentClient;
    private final DispatchClient dispatchClient;
    private final NotificationClient notificationClient;

    public RentalService(
            RentalRepository repository,
            EquipmentClient equipmentClient,
            PaymentClient paymentClient,
            DispatchClient dispatchClient,
            NotificationClient notificationClient) {

        this.repository = repository;
        this.equipmentClient = equipmentClient;
        this.paymentClient = paymentClient;
        this.dispatchClient = dispatchClient;
        this.notificationClient = notificationClient;
    }

    // CREATE RENTAL WITH PAYMENT, DISPATCH AND NOTIFICATION
    public Rental saveRental(Rental rental, Double dailyRate) {

        if (rental.getStartDate() == null ||
                rental.getEndDate() == null) {
            throw new IllegalArgumentException(
                    "Start date and end date are required");
        }

        if (!rental.getEndDate().isAfter(rental.getStartDate())) {
            throw new IllegalArgumentException(
                    "End date must be after start date");
        }

        if (dailyRate == null || dailyRate <= 0) {
            throw new IllegalArgumentException(
                    "Daily rate must be greater than zero");
        }

        boolean available = equipmentClient.isEquipmentAvailable(
                rental.getEquipmentId());

        if (!available) {
            throw new IllegalArgumentException(
                    "Equipment is not available for rental");
        }

        long duration = ChronoUnit.DAYS.between(
                rental.getStartDate(),
                rental.getEndDate());

        rental.setDuration(duration);
        rental.setTotalAmount(duration * dailyRate);
        rental.setStatus("PENDING");

        Rental savedRental = repository.save(rental);

        try {
            // STEP 1: PROCESS PAYMENT
            PaymentClient.PaymentRequest paymentRequest =
                    new PaymentClient.PaymentRequest(
                            savedRental.getId(),
                            savedRental.getTotalAmount(),
                            "UPI",
                            "PENDING");

            PaymentClient.PaymentResponse paymentResponse =
                    paymentClient.createPayment(paymentRequest);

            if (paymentResponse == null ||
                    !"SUCCESS".equalsIgnoreCase(
                            paymentResponse.getPaymentStatus())) {

                savedRental.setStatus("PAYMENT_FAILED");
                return repository.save(savedRental);
            }

            savedRental.setPaymentId(paymentResponse.getId());
            savedRental.setStatus("CONFIRMED");
            savedRental = repository.save(savedRental);

            // STEP 2: CREATE DISPATCH
            DispatchClient.DispatchRequest dispatchRequest =
                    new DispatchClient.DispatchRequest(
                            savedRental.getId(),
                            savedRental.getEquipmentId(),
                            "Customer Construction Site",
                            savedRental.getStartDate().toString(),
                            "PENDING",
                            "Driver Not Assigned");

            DispatchClient.DispatchResponse dispatchResponse =
                    dispatchClient.createDispatch(dispatchRequest);

            if (dispatchResponse == null ||
                    dispatchResponse.getId() == null) {
                throw new IllegalStateException(
                        "Dispatch creation failed");
            }

            // STEP 3: CREATE NOTIFICATION
            NotificationClient.NotificationRequest notificationRequest =
                    new NotificationClient.NotificationRequest(
                            "Contractor " + savedRental.getContractorId(),
                            "Rental " + savedRental.getId()
                                    + " confirmed. Equipment "
                                    + savedRental.getEquipmentId()
                                    + " is scheduled for dispatch on "
                                    + savedRental.getStartDate(),
                            "RENTAL_CONFIRMATION",
                            "SENT");

            NotificationClient.NotificationResponse notificationResponse =
                    notificationClient.createNotification(
                            notificationRequest);

            if (notificationResponse == null ||
                    notificationResponse.getId() == null) {
                throw new IllegalStateException(
                        "Notification creation failed");
            }

            return savedRental;

        } catch (Exception e) {

            savedRental.setStatus("INTEGRATION_FAILED");
            repository.save(savedRental);

            throw new IllegalArgumentException(
                    "Rental integration failed: " + e.getMessage());
        }
    }

    // GET ALL RENTALS
    public List<Rental> getAllRentals() {
        return repository.findAll();
    }

    // GET RENTAL BY ID
    public Rental getRentalById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE RENTAL
    public Rental updateRental(
            Long id,
            Rental rental,
            Double dailyRate) {

        Rental existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        if (rental.getStartDate() == null ||
                rental.getEndDate() == null) {
            throw new IllegalArgumentException(
                    "Start date and end date are required");
        }

        if (!rental.getEndDate().isAfter(rental.getStartDate())) {
            throw new IllegalArgumentException(
                    "End date must be after start date");
        }

        if (dailyRate == null || dailyRate <= 0) {
            throw new IllegalArgumentException(
                    "Daily rate must be greater than zero");
        }

        long duration = ChronoUnit.DAYS.between(
                rental.getStartDate(),
                rental.getEndDate());

        existing.setContractorId(rental.getContractorId());
        existing.setEquipmentId(rental.getEquipmentId());
        existing.setStartDate(rental.getStartDate());
        existing.setEndDate(rental.getEndDate());
        existing.setDuration(duration);
        existing.setTotalAmount(duration * dailyRate);

        if (rental.getStatus() != null) {
            existing.setStatus(rental.getStatus());
        }

        return repository.save(existing);
    }

    // DELETE RENTAL
    public boolean deleteRental(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
