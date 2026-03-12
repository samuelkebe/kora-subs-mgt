package com.itcentrex.domain.services;


import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.ports.driver.PaymentPortDriver;
import com.itcentrex.domain.ports.driving.recipients.PaySkyRecipient;
import com.itcentrex.domain.requests.PayByCarteRequest;
import com.itcentrex.domain.requests.PayByQrRequest;
import com.itcentrex.domain.requests.RefundTransactionsRequest;
import com.itcentrex.domain.responses.PayByCardResponse;
import com.itcentrex.domain.responses.PayByQrResponse;
import com.itcentrex.domain.responses.RefundTransactionResponse;

@DomaineService
public class PaymentService implements PaymentPortDriver {

	private final PaySkyRecipient paySkyRecipient;

	public PaymentService(PaySkyRecipient paySkyRecipient) {
		this.paySkyRecipient = paySkyRecipient;
	}

	@Override
	public PayByCardResponse payByCard(PayByCarteRequest payByCardRequest) {
		 return paySkyRecipient.payByCard(payByCardRequest);
	}

	@Override
	public PayByQrResponse payByQr(PayByQrRequest payByQrRequest) {
	return 	paySkyRecipient.payByQrCode(payByQrRequest);
	}

	@Override
	public RefundTransactionResponse refundTransaction(RefundTransactionsRequest refundTransactionRequest) {
		 return  paySkyRecipient.refundTransaction(refundTransactionRequest);
	}
}
