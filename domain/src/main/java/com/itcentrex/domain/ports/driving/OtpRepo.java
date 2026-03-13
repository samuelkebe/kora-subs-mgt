package com.itcentrex.domain.ports.driving;


import com.itcentrex.domain.models.OTP;

public interface OtpRepo {

   OTP genererUnOtp(OTP otp);
   OTP getOtpByCode(String code);
   void updateOtp(OTP otp);
}
