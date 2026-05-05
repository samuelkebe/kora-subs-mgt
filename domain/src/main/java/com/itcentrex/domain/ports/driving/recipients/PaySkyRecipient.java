package com.itcentrex.domain.ports.driving.recipients;

import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.models.paySky.MerchandDetail;
import com.itcentrex.domain.requests.*;
import com.itcentrex.domain.responses.*;

import java.util.List;

public interface PaySkyRecipient {
	AuthResponse authentification();

	MerchantSuccessResponse createMerchandRequest(MerchantRequest merchantRequest);

	List<Coutries> getCountriesWithCities();

	List<CategoryCode> getCategoryCodes();
	MerchandDetail getMerchantDetail(MerchantDetailRequest merchantDetailRequest);


    List<Bank> getBanks();

	PayByCardResponse payByCard(PayByCarteRequest payByCardRequest);

	PayByQrResponse payByQrCode(PayByQrRequest payByQrRequest);

	RefundTransactionResponse refundTransaction(RefundTransactionsRequest refundTransactionRequest);
	FilterTransactionsResponse filterTransactions(FilterTransactionsRequest filterTransactionsRequest);

}
