package com.itcentrex.adapters.ports.driver.facades;


import com.itcentrex.adapters.config.AuthService;
import com.itcentrex.adapters.entites.UtilisateurEntity;
import com.itcentrex.adapters.requestModel.SignUpRequest;
import com.itcentrex.domain.models.Utilisateur;
import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.ports.driver.MerchandPortDriver;
import com.itcentrex.domain.requests.MerchantRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MarchandFacade {

	@Autowired
	private MerchandPortDriver merchandPortDriver;
	@Autowired
	private AuthService authService;


	public void enrolerMarchand(MerchantRequest merchantRequest) {
		String enrolerMarchand = merchandPortDriver.enrolerMarchand(merchantRequest);
		if (enrolerMarchand != null) {
			SignUpRequest signUpRequest = new SignUpRequest();
			signUpRequest.setLogin(merchantRequest.getEmail());
			signUpRequest.setPassword("admin");
			signUpRequest.setRefMarchand(enrolerMarchand);
			authService.singup(signUpRequest);
		}

	}
	public List<Bank> getBanks(){
		return merchandPortDriver.getBanks();
	}

	public List<CategoryCode> getCategoryCodes() {
		return merchandPortDriver.getCategoryCodes();
    }

	public List<Coutries> getCountriesWithCities() {
		return merchandPortDriver.getCountriesWithCities();
	}
}
