package com.itcentrex.domain.ports.driving.recipients;

import com.itcentrex.domain.requests.CongeRequest;

public interface CongeRecipient {
    void creerConge(CongeRequest congeRequest);
}
