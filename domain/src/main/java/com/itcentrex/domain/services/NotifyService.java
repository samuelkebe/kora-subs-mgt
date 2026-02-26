package com.itcentrex.domain.services;

import com.itcentrex.domain.apiRequest.MailRequest;
import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.ports.driver.NotifyDriver;
import com.itcentrex.domain.ports.driving.recipients.NotifyRecipient;

@DomaineService

public class NotifyService implements NotifyDriver {
    private final NotifyRecipient notifyRecipient;

    public NotifyService(NotifyRecipient notifyRecipient) {
        this.notifyRecipient = notifyRecipient;
    }


    @Override
    public void envoyerMail(MailRequest mailRequest) {
        notifyRecipient.envoyerMail(mailRequest);
    }
}
