package com.itcentrex.adapters.ports.driving.impl;

import com.itcentrex.adapters.config.JwtAuthFilter;
import com.itcentrex.domain.apiRequest.MailRequest;

import com.itcentrex.domain.ports.driving.recipients.NotifyRecipient;
import com.itcentrex.domain.requests.SmsRequest;
import lombok.extern.slf4j.Slf4j;
import org.primefaces.util.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;


@Component
public class NotifyRecipientImpl implements NotifyRecipient {
    private static final String JAVA_MAIL_FILE = "classpath:mail/html/";
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${GIM_NOTIFY_URL}")
    private String GIM_NOTIFY_URL;

    private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);

    @Autowired
    private ResourceLoader resourceLoader;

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

    @Override
    public String formatMail(String name, Map<String, String> params) throws IOException {
        try {
            // Vérification du nom du fichier
            if (name == null) {
                throw new IOException("Le nom du fichier ne peut être null");
            }

            // Chargement de la ressource
            Resource resource = resourceLoader.getResource("classpath:mail/html/" + name);
            if (!resource.exists()) {
                throw new IOException(String.format("Le fichier %s est introuvable.", name));
            }

            // Lecture du contenu du fichier
            String fileContent;
            try (InputStream inputStream = resource.getInputStream()) {
                fileContent = IOUtils.toString(inputStream, StandardCharsets.UTF_8);
            }

            // Remplacement des placeholders par les valeurs des paramètres
            for (Map.Entry<String, String> param : params.entrySet()) {
                fileContent = fileContent.replace(param.getKey(), param.getValue());
            }

            return fileContent;
        } catch (Exception e) {
            // Journalisation de l'erreur
            log.error("Erreur lors du formatage du mail : {}", e.getMessage(), e);

            // Relance de l'exception
            throw new RuntimeException("Une erreur est survenue au niveau du serveur", e);
        }

    }

    @Override
    public Boolean envoyerSms(SmsRequest smsRequest) {
        try {
            log.info("TRANSMISSION DE SMS");
            String url = GIM_NOTIFY_URL + "/sms/envoyer";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<SmsRequest> httpEntity = new HttpEntity<>(smsRequest, headers);

            ResponseEntity<Boolean> response = restTemplate.exchange(url, HttpMethod.POST, httpEntity, Boolean.class);
//            if (!response.getStatusCode().is2xxSuccessful()) {
//                throw new RuntimeException("L'envoi du sms a echoué");
//            }
            return response.getBody();
        } catch (Exception e) {
            log.error("Erreur lors de l'envoi du SMS : {}", e.getMessage());
//            throw new RuntimeException("Une erreur est survenue au niveau du serveur");
            return false;
        }
    }


}
