package com.itcentrex.domain.ports.driver;


import com.itcentrex.domain.models.OTP;

public interface OtpPort {
   OTP genererSmsOtp(String destinataire);
   OTP genererMailOtp(String destinataire);
   boolean verifierOtp(String code);
   void updateOtp(String code);
   OTP genererOtp();
}
