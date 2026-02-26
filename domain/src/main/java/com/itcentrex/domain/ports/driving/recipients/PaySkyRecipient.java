package com.itcentrex.domain.ports.driving.recipients;

import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.requests.MerchantRequest;
import com.itcentrex.domain.requests.PayByCarteRequest;
import com.itcentrex.domain.requests.PayByQrRequest;
import com.itcentrex.domain.requests.RefundTransactionsRequest;
import com.itcentrex.domain.responses.*;

import java.util.List;

public interface PaySkyRecipient {
    AuthResponse authentification();

    MerchantSuccessResponse createMerchandRequest(MerchantRequest merchantRequest);
    List<Coutries> getCountriesWithCities();
    List<CategoryCode> getCategoryCodes();
    List<Bank> getBanks();


    PayByCardResponse payByCard(PayByCarteRequest payByCardRequest);

    PayByQrResponse payByQrCode(PayByQrRequest payByQrRequest);

    RefundTransactionResponse refundTransaction(RefundTransactionsRequest refundTransactionRequest);

}
