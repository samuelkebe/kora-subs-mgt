package com.itcentrex.adapters.ports.driver.facades;

import com.itcentrex.domain.ports.driver.OtpPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@AllArgsConstructor
@Component
public class OtpFacade {

    private final OtpPort otpPort;



    public void genererCodeOtp(String email) throws IOException {
        otpPort.genererMailOtp(email);
    }
    public void genererSMSOtp(String numero) throws IOException {
        otpPort.genererSmsOtp(numero);
    }


    public Boolean verifierOtp(String otp) {
        return otpPort.verifierOtp(otp);
    }


}
