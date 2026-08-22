package com.itcentrex.adapters.ports.driving.impl;

import com.itcentrex.domain.ports.driving.recipients.CongeRecipient;
import com.itcentrex.domain.requests.CongeRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@Slf4j
public class CongeRecipientImpl implements CongeRecipient {
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${CONGE_SERVICE_URL:http://localhost:1002}")
    private String congeServiceUrl;

    @Override
    public void creerConge(CongeRequest congeRequest) {
        try {
            String url = congeServiceUrl + "/api/v1/conge/creer";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<CongeRequest> httpEntity = new HttpEntity<>(congeRequest, headers);

            ResponseEntity<Boolean> response = restTemplate.exchange(
                    url, HttpMethod.POST, httpEntity, Boolean.class
            );

            if (!response.getStatusCode().is2xxSuccessful()) {
                log.error("Échec de la création du congé: {}", response.getStatusCode());
            }

        } catch (Exception e) {
            log.error("Erreur lors de la création du congé: {}", e.getMessage());
        }
    }
}
