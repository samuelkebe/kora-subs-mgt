package com.itcentrex.domain.services;


import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.exceptions.BadRequestException;
import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.models.paySky.Merchand;
import com.itcentrex.domain.ports.driver.paySky.MerchandPortDriver;
import com.itcentrex.domain.ports.driving.MerchandPortDriving;
import com.itcentrex.domain.ports.driving.paySky.PaySkyRecipient;
import com.itcentrex.domain.requests.MerchantRequest;
import com.itcentrex.domain.responses.MerchantSuccessResponse;

import java.util.List;

@DomaineService
public class MerchandService implements MerchandPortDriver {

    private final MerchandPortDriving merchandPortDriving;
    private final PaySkyRecipient paySkyRecipient;
    static  List<String> uemoaCodesIso =List.of(
            "BEN",
            "BFA",
            "CIV",
            "GNB",
            "MLI",
            "NER",
            "SEN",
            "TGO");

    public MerchandService(MerchandPortDriving merchandPortDriving, PaySkyRecipient paySkyRecipient) {
        this.merchandPortDriving = merchandPortDriving;
        this.paySkyRecipient = paySkyRecipient;
    }

    private static void validateMerchant(MerchantRequest merchantRequest) {
        if (merchantRequest.getMerchantName() == null || merchantRequest.getMerchantName().isEmpty()) {
            throw new BadRequestException("Merchant's name is required");
        }
        if ((merchantRequest.getBankId() == null)) {
            throw new BadRequestException("Bank id is required");
        }

        if (merchantRequest.getAcquirerMerchantId()== null) {
            throw new BadRequestException("Acquired merchant id is required");
        }


        if (merchantRequest.getFullName() == null || merchantRequest.getFullName().isEmpty()) {
            throw new BadRequestException("Merchant's full name is required");
        }

        if (merchantRequest.getCategoryCodeId() == null || merchantRequest.getCategoryCodeId() < 0) {
            throw new BadRequestException("Merchant's category is required");
        }

        if (merchantRequest.getCountryId() == null || merchantRequest.getCountryId() < 0) {
            throw new BadRequestException("Merchant's country is required");
        }

        if (merchantRequest.getStateId() == null || merchantRequest.getStateId() < 0) {
            throw new BadRequestException("Merchant's state is required");
        }

        if (merchantRequest.getAddress1() == null || merchantRequest.getAddress1().isEmpty()) {
            throw new BadRequestException("Merchant's address is required");
        }

        if (merchantRequest.getContactPersonMobile() == null || merchantRequest.getContactPersonMobile().isEmpty()) {
            throw new BadRequestException("Merchant's contact mobile is required");
        }


    }


    private static void chekMerchantResponse(MerchantSuccessResponse merchandResponse) {
        if (merchandResponse.getMerchantId() == null && merchandResponse.getTerminalId() == null) {
            throw new BadRequestException("Merchant not created");
        }
    }

    private static Merchand buildMarchandToSave(MerchantRequest merchantRequest, MerchantSuccessResponse merchandResponse) {

        return new Merchand.Builder()
                .address1(merchantRequest.getAddress1())
                .contactPersonMobile(merchantRequest.getContactPersonMobile())
                .email(merchantRequest.getEmail())
                .fullName(merchantRequest.getFullName())
                .merchantName(merchantRequest.getMerchantName())
                .acquirerMerchantId(merchantRequest.getAcquirerMerchantId())
                .bankId(merchantRequest.getBankId())
                .countryId(merchantRequest.getCountryId())
                .categoryCodeId(merchantRequest.getCategoryCodeId())
                .merchantId(merchandResponse.getMerchantId())
                .isQRLink(merchantRequest.getQRLink())
                .terminalId(merchandResponse.getTerminalId())
                .decryptedMerchantSecureKey(merchandResponse.getDecryptedMerchantSecureKey())
                .build();


    }

    @Override
    public void enrolerMarchand(MerchantRequest merchantRequest) {
        System.out.println("enrolerMarchand MerchantRequest  :::: " + merchantRequest);
        validateMerchant(merchantRequest);

        merchantRequest.setEnableTermsAndConditions(true);
        merchantRequest.setQRLink(true);
        merchantRequest.setGimEnabled(true);
        merchantRequest.setMerchantUserCanRefund(true);

        MerchantSuccessResponse merchandResponse = paySkyRecipient.createMerchandRequest(merchantRequest);

        System.out.println("MerchantSuccessResponse ::::::::::: " + merchandResponse.toString());


        chekMerchantResponse(merchandResponse);

        Merchand merchandToSave = buildMarchandToSave(merchantRequest, merchandResponse);
        merchandPortDriving.saveMerchand(merchandToSave);
    }

    @Override
    public List<CategoryCode> getCategoryCodes() {
        return paySkyRecipient.getCategoryCodes();
    }

    @Override
    public List<Coutries> getCountriesWithCities() {
        List<Coutries> uemoaCoutries = paySkyRecipient.getCountriesWithCities()
                .stream()
                .filter(coutries -> uemoaCodesIso.contains(coutries.getIso()))
                .toList();
        return uemoaCoutries;
    }

    @Override
    public List<Bank> getBanks() {
        return paySkyRecipient.getBanks();
    }
}
