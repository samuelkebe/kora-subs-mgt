package com.itcentrex.domain.ports.driver;

import com.itcentrex.domain.apiRequest.MailRequest;

public interface NotifyDriver {
    void envoyerMail(MailRequest mailRequest);

}
