package com.itcentrex.domain.ports.driving.recipients;

import com.itcentrex.domain.requests.PointageRequest;

public interface PointageRecipient {
    Boolean pointer(PointageRequest pointageRequest);
}
