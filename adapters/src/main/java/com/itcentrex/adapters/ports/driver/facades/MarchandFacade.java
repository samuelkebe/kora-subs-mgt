package com.itcentrex.adapters.ports.driver.facades;


import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.models.paySky.MerchandDetail;
import com.itcentrex.domain.ports.driver.MerchandPortDriver;
import com.itcentrex.domain.requests.MerchantDetailRequest;
import com.itcentrex.domain.requests.MerchantRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class MarchandFacade {

	@Autowired
	private MerchandPortDriver merchandPortDriver;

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

	public MerchandDetail getMerchandDetail(MerchantDetailRequest merchantDetailRequest) {
		return merchandPortDriver.getMerchantDetail(merchantDetailRequest);
	}

	public List<Coutries> getCountriesWithCities() {
		return merchandPortDriver.getCountriesWithCities();
	}
}
