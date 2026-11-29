
package com.buildasset.rental.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class PaymentClient {

    private final RestClient restClient;

    public PaymentClient(
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder builder) {

        this.restClient = builder
                .baseUrl("http://PAYMENT-SERVICE")
                .build();
    }

    public PaymentResponse createPayment(PaymentRequest request) {

        return restClient.post()
                .uri("/payments")
                .body(request)
                .retrieve()
                .body(PaymentResponse.class);
    }

    public static class PaymentRequest {

        private Long rentalId;
        private Double amount;
        private String paymentMethod;
        private String paymentStatus;

        public PaymentRequest() {
        }

        public PaymentRequest(Long rentalId, Double amount,
                String paymentMethod, String paymentStatus) {
            this.rentalId = rentalId;
            this.amount = amount;
            this.paymentMethod = paymentMethod;
            this.paymentStatus = paymentStatus;
        }

        public Long getRentalId() { return rentalId; }
        public void setRentalId(Long rentalId) { this.rentalId = rentalId; }

        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }

        public String getPaymentMethod() { return paymentMethod; }
        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public String getPaymentStatus() { return paymentStatus; }
        public void setPaymentStatus(String paymentStatus) {
            this.paymentStatus = paymentStatus;
        }
    }

    public static class PaymentResponse {

        private Long id;
        private Long rentalId;
        private Double amount;
        private String paymentMethod;
        private String paymentStatus;

        public PaymentResponse() {
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public Long getRentalId() { return rentalId; }
        public void setRentalId(Long rentalId) { this.rentalId = rentalId; }

        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }

        public String getPaymentMethod() { return paymentMethod; }
        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public String getPaymentStatus() { return paymentStatus; }
        public void setPaymentStatus(String paymentStatus) {
            this.paymentStatus = paymentStatus;
        }
    }
}
