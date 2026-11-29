
package com.buildasset.rental.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.client.RestClient;

@Service
public class EquipmentClient {

    private final RestClient restClient;

    public EquipmentClient(
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder builder) {

        this.restClient = builder
                .baseUrl("http://EQUIPMENT-SERVICE")
                .build();
    }

    public boolean isEquipmentAvailable(Long equipmentId) {

        Boolean available = restClient.get()
                .uri("/equipment/{id}/availability", equipmentId)
                .retrieve()
                .body(Boolean.class);

        return Boolean.TRUE.equals(available);
    }
}
