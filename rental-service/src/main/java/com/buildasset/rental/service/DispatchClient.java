
package com.buildasset.rental.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class DispatchClient {

    private final RestClient restClient;

    public DispatchClient(
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder builder) {

        this.restClient = builder
                .baseUrl("http://DISPATCH-SERVICE")
                .build();
    }

    public DispatchResponse createDispatch(
            DispatchRequest request) {

        return restClient.post()
                .uri("/dispatch")
                .body(request)
                .retrieve()
                .body(DispatchResponse.class);
    }

    public static class DispatchRequest {

        private Long rentalId;
        private Long equipmentId;
        private String siteLocation;
        private String dispatchDate;
        private String status;
        private String driverName;

        public DispatchRequest() {}

        public DispatchRequest(Long rentalId, Long equipmentId,
                String siteLocation, String dispatchDate,
                String status, String driverName) {
            this.rentalId = rentalId;
            this.equipmentId = equipmentId;
            this.siteLocation = siteLocation;
            this.dispatchDate = dispatchDate;
            this.status = status;
            this.driverName = driverName;
        }

        public Long getRentalId() { return rentalId; }
        public void setRentalId(Long rentalId) { this.rentalId = rentalId; }

        public Long getEquipmentId() { return equipmentId; }
        public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }

        public String getSiteLocation() { return siteLocation; }
        public void setSiteLocation(String siteLocation) { this.siteLocation = siteLocation; }

        public String getDispatchDate() { return dispatchDate; }
        public void setDispatchDate(String dispatchDate) { this.dispatchDate = dispatchDate; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        public String getDriverName() { return driverName; }
        public void setDriverName(String driverName) { this.driverName = driverName; }
    }

    public static class DispatchResponse {

        private Long id;
        private Long rentalId;
        private Long equipmentId;
        private String status;

        public DispatchResponse() {}

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public Long getRentalId() { return rentalId; }
        public void setRentalId(Long rentalId) { this.rentalId = rentalId; }

        public Long getEquipmentId() { return equipmentId; }
        public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}
