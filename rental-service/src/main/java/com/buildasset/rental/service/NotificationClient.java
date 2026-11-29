
package com.buildasset.rental.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class NotificationClient {

    private final RestClient restClient;

    public NotificationClient(
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder builder) {

        this.restClient = builder
                .baseUrl("http://NOTIFICATION-SERVICE")
                .build();
    }

    public NotificationResponse createNotification(
            NotificationRequest request) {

        return restClient.post()
                .uri("/notifications")
                .body(request)
                .retrieve()
                .body(NotificationResponse.class);
    }

    public static class NotificationRequest {

        private String recipient;
        private String message;
        private String notificationType;
        private String status;

        public NotificationRequest() {}

        public NotificationRequest(String recipient,
                String message, String notificationType,
                String status) {
            this.recipient = recipient;
            this.message = message;
            this.notificationType = notificationType;
            this.status = status;
        }

        public String getRecipient() { return recipient; }
        public void setRecipient(String recipient) {
            this.recipient = recipient;
        }

        public String getMessage() { return message; }
        public void setMessage(String message) {
            this.message = message;
        }

        public String getNotificationType() {
            return notificationType;
        }
        public void setNotificationType(String notificationType) {
            this.notificationType = notificationType;
        }

        public String getStatus() { return status; }
        public void setStatus(String status) {
            this.status = status;
        }
    }

    public static class NotificationResponse {

        private Long id;
        private String recipient;
        private String message;
        private String notificationType;
        private String status;

        public NotificationResponse() {}

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getRecipient() { return recipient; }
        public void setRecipient(String recipient) {
            this.recipient = recipient;
        }

        public String getMessage() { return message; }
        public void setMessage(String message) {
            this.message = message;
        }

        public String getNotificationType() {
            return notificationType;
        }
        public void setNotificationType(String notificationType) {
            this.notificationType = notificationType;
        }

        public String getStatus() { return status; }
        public void setStatus(String status) {
            this.status = status;
        }
    }
}
