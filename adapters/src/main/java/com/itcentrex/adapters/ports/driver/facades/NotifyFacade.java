package com.itcentrex.adapters.ports.driver.facades;

import com.itcentrex.domain.apiRequest.MailRequest;
import com.itcentrex.domain.ports.driver.NotifyDriver;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;

@AllArgsConstructor
@Component
public class NotifyFacade {

    private final NotifyDriver notifyDriver;

    public void envoyerMail(MailRequest mailRequest) {
        notifyDriver.envoyerMail(mailRequest);
    }
    public String formatMail(String name, Map<String, String> params) throws IOException {
        return notifyDriver.formatMail(name, params);
    }



}
