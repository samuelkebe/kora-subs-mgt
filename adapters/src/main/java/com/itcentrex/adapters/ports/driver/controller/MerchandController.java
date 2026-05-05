package com.itcentrex.adapters.ports.driver.controller;

import com.itcentrex.adapters.ports.driver.apiException.ResponseApi;
import com.itcentrex.adapters.ports.driver.facades.MarchandFacade;
import com.itcentrex.adapters.requestModel.paySky.MerchandRequest;
import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.models.paySky.MerchandDetail;
import com.itcentrex.domain.requests.MerchantDetailRequest;
import com.itcentrex.domain.requests.MerchantRequest;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Gestion des marchands")
@RequestMapping("/api/v1/marchands")
public class MerchandController {

	private static final Logger log = LoggerFactory.getLogger(MerchandController.class);
	private final MarchandFacade marchandFacade;

	public MerchandController(MarchandFacade marchandFacade) {
		this.marchandFacade = marchandFacade;
	}

	@PostMapping
	public ResponseEntity<ResponseApi> enrolerMarchand(@RequestBody MerchandRequest request) {
		log.info("MerchandRequest : {}", request);
		MerchantRequest domain = MerchandRequest.toDomain(request);
		log.info("MerchantRequest domain : {}", domain);
		marchandFacade.enrolerMarchand(domain);
		return new ResponseEntity<>(new ResponseApi("Success", HttpStatus.OK.value(), null), HttpStatus.OK);
	}

	/**
	 * Récupération des pays avec leurs villes
	 */
	@GetMapping("/countriesWithCities")
	public ResponseEntity<ResponseApi> getCountriesWithCities() {
		List<Coutries> coutries = marchandFacade.getCountriesWithCities();
		return new ResponseEntity<>(new ResponseApi("Success", HttpStatus.OK.value(), coutries), HttpStatus.OK);
	}

	/**
	 * Récupération des détails du marchand par marchandId
	 */
	@PostMapping("/merchantDetails")
	public ResponseEntity<ResponseApi> getMerchantDetail(@RequestBody MerchantDetailRequest merchantDetailRequest) {
		 MerchandDetail marchandDetail = marchandFacade.getMerchandDetail(merchantDetailRequest);
		return new ResponseEntity<>(new ResponseApi("Success", HttpStatus.OK.value(), marchandDetail), HttpStatus.OK);
	}


	/**
	 * Récupération des catégories marchandes
	 */
	@GetMapping("/categoriesCodes")
	public ResponseEntity<ResponseApi> getCategoryCodes() {
		List<CategoryCode> categoryCodes = marchandFacade.getCategoryCodes();
		return new ResponseEntity<>(new ResponseApi("Success", HttpStatus.OK.value(), categoryCodes), HttpStatus.OK);
	}

	@GetMapping("/banks")
	public ResponseEntity<ResponseApi> getBanks() {
		List<Bank> banks = marchandFacade.getBanks();
		return new ResponseEntity<>(new ResponseApi("Success", HttpStatus.OK.value(), banks), HttpStatus.OK);
	}
}

