package com.itcentrex.domain.ports.driver;

import com.itcentrex.domain.apiRequest.MailRequest;

import java.io.IOException;
import java.util.Map;

public interface NotifyDriver {
    void envoyerMail(MailRequest mailRequest);
    String formatMail(String name, Map<String, String> params) throws IOException;


}
