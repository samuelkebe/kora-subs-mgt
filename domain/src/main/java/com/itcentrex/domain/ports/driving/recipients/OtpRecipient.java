package com.itcentrex.domain.ports.driving.recipients;


import com.itcentrex.domain.responses.GetGimOtpResponse;

public interface OtpRecipient {

    Boolean verifyOtp(String otp);

    GetGimOtpResponse generateOtp();

}
