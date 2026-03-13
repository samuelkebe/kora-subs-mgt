package com.itcentrex.adapters.ports.driving.impl;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.itcentrex.domain.ports.driving.recipients.OtpRecipient;
import com.itcentrex.domain.responses.GetGimOtpResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@Slf4j
@Primary
@Component
public class GimOtpRepoImpl implements OtpRecipient {
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    @Value("${GIM_OTP_URL}")
    private String GIM_OTP_URL;


    @Override
    public Boolean verifyOtp(String otp) {
        try {
            String url = UriComponentsBuilder.fromHttpUrl(GIM_OTP_URL + "/otp/verifier-otp").queryParam("code", otp).toUriString();
            System.out.println("url:::::" + url);
            ResponseEntity<Map> exchange = restTemplate.exchange(url, HttpMethod.PUT, null, Map.class);
            System.out.println("exchange:::::" + exchange.getBody());
            Map<String, Object> body = (Map<String, Object>) exchange.getBody();
            return objectMapper.convertValue(body.get("body"), Boolean.class);
        } catch (HttpClientErrorException | HttpServerErrorException | ResourceAccessException e) {
            e.printStackTrace();
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public GetGimOtpResponse generateOtp() {
        try {
            String url = UriComponentsBuilder.fromHttpUrl(GIM_OTP_URL + "/otp/generer-otp").toUriString();
            ResponseEntity<Map> exchange = restTemplate.exchange(url, HttpMethod.POST, null, Map.class);
            Map<String, Object> body = (Map<String, Object>) exchange.getBody();
            log.info("Code OTP généré avec succès");
            return objectMapper.convertValue(body.get("body"), GetGimOtpResponse.class);
        } catch (HttpClientErrorException | HttpServerErrorException | ResourceAccessException e) {
            e.printStackTrace();
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

}
