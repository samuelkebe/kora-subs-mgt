package com.itcentrex.adapters.ports.driver.facades;


import com.itcentrex.adapters.config.AuthService;
import com.itcentrex.adapters.config.JwtAuthFilter;
import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.ports.driver.MerchandPortDriver;
import com.itcentrex.domain.requests.MerchantRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class MarchandFacade {

	private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);
	@Autowired
	private MerchandPortDriver merchandPortDriver;
	@Autowired
	private AuthService authService;
	@Autowired
	private NotifyFacade notifyFacade;

	@Transactional
	public void enrolerMarchand(MerchantRequest merchantRequest) {
		merchandPortDriver.enrolerMarchand(merchantRequest);
	}

	public List<Bank> getBanks() {
		return merchandPortDriver.getBanks();
	}

	public List<CategoryCode> getCategoryCodes() {
		return merchandPortDriver.getCategoryCodes();
	}

	public List<Coutries> getCountriesWithCities() {
		return merchandPortDriver.getCountriesWithCities();
	}
}
