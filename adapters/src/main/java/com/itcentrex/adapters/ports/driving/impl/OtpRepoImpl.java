package com.itcentrex.adapters.ports.driving.impl;

import com.itcentrex.adapters.entites.OTPEntity;
import com.itcentrex.adapters.ports.driving.repositories.OtpRepository;
import com.itcentrex.domain.models.OTP;
import com.itcentrex.domain.ports.driving.OtpRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class OtpRepoImpl implements OtpRepo {

    private final OtpRepository repository;


    @Override
    public OTP genererUnOtp(OTP otp) {
        return repository.save(OTPEntity.toEntity(otp)).toDomain();
    }

    @Override
    public OTP getOtpByCode(String code) {
        OTPEntity otpEntity = repository.findByCode(code);
        if (otpEntity == null)return null;
        return otpEntity.toDomain();
    }

    @Override
    public void updateOtp(OTP otp) {
        repository.save(OTPEntity.toEntity(otp));
    }
}
