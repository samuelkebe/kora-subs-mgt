package com.itcentrex.domain.ports.driving.recipients;


import com.itcentrex.domain.apiRequest.MailRequest;

import java.io.IOException;
import java.util.Map;

public interface NotifyRecipient {

    Boolean envoyerMail(MailRequest mRequest);
    String formatMail(String string, Map<String, String> messageParams) throws IOException;



}
