
package com.example.payment;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    // CREATE AND PROCESS SIMULATED PAYMENT
    public Payment savePayment(Payment payment) {

        if (payment.getRentalId() == null ||
                payment.getAmount() == null ||
                payment.getAmount() <= 0) {
            throw new IllegalArgumentException(
                    "Valid rental ID and amount are required");
        }

        if (payment.getPaymentMethod() == null ||
                payment.getPaymentMethod().isBlank()) {
            throw new IllegalArgumentException(
                    "Payment method is required");
        }

        payment.setPaymentDate(LocalDate.now());

        // Simulated payment confirmation
        payment.setPaymentStatus("SUCCESS");

        return repository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return repository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Payment updatePayment(Long id, Payment payment) {

        Payment existing = getPaymentById(id);

        if (existing == null) {
            return null;
        }

        existing.setRentalId(payment.getRentalId());
        existing.setAmount(payment.getAmount());
        existing.setPaymentMethod(payment.getPaymentMethod());
        existing.setPaymentStatus(payment.getPaymentStatus());
        existing.setPaymentDate(payment.getPaymentDate());

        return repository.save(existing);
    }

    public void deletePayment(Long id) {
        repository.deleteById(id);
    }
}
