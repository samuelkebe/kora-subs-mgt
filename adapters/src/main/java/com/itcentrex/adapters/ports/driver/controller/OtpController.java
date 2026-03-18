package com.itcentrex.adapters.ports.driver.controller;


import com.itcentrex.adapters.ports.driver.apiException.ResponseApi;
import com.itcentrex.adapters.ports.driver.facades.OtpFacade;
import com.itcentrex.adapters.requestModel.GenererOtpRequest;
import com.itcentrex.adapters.requestModel.VerifierCodeOtpRequest;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@AllArgsConstructor
@RestController
@Tag(name = "Gestion des OTP")
@RequestMapping("/api/v1")
public class OtpController {

	private final OtpFacade otpFacade;

	@PostMapping("/verifier-otp")
	public ResponseEntity<?> verifierOtp(@RequestBody VerifierCodeOtpRequest verifierCodeOtpRequest) {
		String message;
		Boolean isExist = otpFacade.verifierOtp(verifierCodeOtpRequest.getOtp());
		if (isExist) {
			message = "Code OTP validé avec succès ";
		} else {
			message = "Code OTP invalide";
		}
		ResponseApi responseApi = new ResponseApi(message, HttpStatus.OK.value(), isExist);
		return new ResponseEntity<>(responseApi, HttpStatus.OK);
	}

	@PostMapping("/sms/generer-otp")
	public ResponseEntity<?> genererCodeOtpBySMS(@RequestBody GenererOtpRequest genererOtpRequest) throws IOException {
		otpFacade.genererSMSOtp(genererOtpRequest.getNumero());
		return new ResponseEntity<>(new ResponseApi("Code OTP généré avec succès", HttpStatus.OK.value(), null), HttpStatus.OK);
	}

	@PostMapping("/email/generer-otp")
	public ResponseEntity<?> genererCodeOtpByEmail(@RequestBody GenererOtpRequest genererOtpRequest) throws IOException {
		otpFacade.genererCodeOtp(genererOtpRequest.getEmail());
		return new ResponseEntity<>(new ResponseApi("Code OTP généré avec succès", HttpStatus.OK.value(), null), HttpStatus.OK);
	}

}
