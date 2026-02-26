package com.itcentrex.adapters.ports.driving.impl;

import com.itcentrex.domain.apiRequest.MailRequest;

import com.itcentrex.domain.ports.driving.recipients.NotifyRecipient;
import lombok.extern.slf4j.Slf4j;
import org.primefaces.util.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;



@Component
@Slf4j
public class NotifyRecipientImpl implements NotifyRecipient {
    private static final String JAVA_MAIL_FILE = "classpath:mail/html/";
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${GIM_NOTIFY_URL}")
    private String GIM_NOTIFY_URL;

//    @Autowired
//    private ResourceLoader resourceLoader;

    @Override
    public Boolean envoyerMail(MailRequest mRequest) {
        try {
            String url = GIM_NOTIFY_URL + "/mail/envoyer";

            //  Création des headers avec Content-Type JSON
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            //  Création de l'entité HTTP avec le corps + les headers
            HttpEntity<MailRequest> httpEntity = new HttpEntity<>(mRequest, headers);

            //  Envoi de la requête
            ResponseEntity<Boolean> response = restTemplate.exchange(
                    url, HttpMethod.POST, httpEntity, Boolean.class
            );

            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("L'envoi du mail a échoué");
            }

            return response.getBody();

        } catch (Exception e) {
            e.printStackTrace();


            throw new RuntimeException("Une erreur est survenue au niveau du serveur");
        }
    }



}
