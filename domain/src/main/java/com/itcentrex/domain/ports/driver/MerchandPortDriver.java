package com.itcentrex.domain.ports.driver;


import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.models.paySky.MerchandDetail;
import com.itcentrex.domain.requests.MerchantDetailRequest;
import com.itcentrex.domain.requests.MerchantRequest;

import java.util.List;

public interface MerchandPortDriver {

	void enrolerMarchand(MerchantRequest merchantRequest);

	MerchandDetail getMerchantDetail(MerchantDetailRequest request);

	List<CategoryCode> getCategoryCodes();

	List<Coutries> getCountriesWithCities();

	List<Bank> getBanks();

}
