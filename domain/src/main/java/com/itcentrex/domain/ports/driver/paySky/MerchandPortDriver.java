package com.itcentrex.domain.ports.driver.paySky;



import com.itcentrex.domain.models.paySky.*;
import com.itcentrex.domain.requests.MerchantRequest;

import java.util.List;

public interface MerchandPortDriver {

	void enrolerMarchand(MerchantRequest merchantRequest);
	List<CategoryCode> getCategoryCodes();
	List<Coutries> getCountriesWithCities();

    List<Bank> getBanks();
}
