package com.itcentrex.adapters.ports.driving.impl;

import com.itcentrex.domain.ports.driving.recipients.PointageRecipient;
import com.itcentrex.domain.requests.PointageRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@Slf4j
public class PointageRecipientImpl implements PointageRecipient {
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${POINTAGE_SERVICE_URL:http://localhost:1002}")
    private String pointageServiceUrl;

    @Override
    public Boolean pointer(PointageRequest pointageRequest) {
        try {
            String url = pointageServiceUrl + "/api/v1/pointage/pointer";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<PointageRequest> httpEntity = new HttpEntity<>(pointageRequest, headers);

            ResponseEntity<Boolean> response = restTemplate.exchange(
                    url, HttpMethod.POST, httpEntity, Boolean.class
            );

            if (!response.getStatusCode().is2xxSuccessful()) {
                log.error("Échec du pointage: {}", response.getStatusCode());
                return false;
            }

            return response.getBody();

        } catch (Exception e) {
            log.error("Erreur lors du pointage: {}", e.getMessage());
            return false;
        }
    }
}
