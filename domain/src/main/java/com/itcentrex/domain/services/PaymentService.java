package com.itcentrex.domain.services;


import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.ports.driver.paySky.PaymentPortDriver;
import com.itcentrex.domain.ports.driving.paySky.PaySkyRecipient;
import com.itcentrex.domain.requests.PayByCarteRequest;
import com.itcentrex.domain.requests.PayByQrRequest;
import com.itcentrex.domain.requests.RefundTransactionsRequest;

@DomaineService
public class PaymentService implements PaymentPortDriver {

	private final PaySkyRecipient paySkyRecipient;

	public PaymentService(PaySkyRecipient paySkyRecipient) {
		this.paySkyRecipient = paySkyRecipient;
	}

	@Override
	public void payByCard(PayByCarteRequest payByCardRequest) {
		paySkyRecipient.payByCard(payByCardRequest);
	}

	@Override
	public void payByQr(PayByQrRequest payByQrRequest) {
		paySkyRecipient.payByQrCode(payByQrRequest);
	}

	@Override
	public void refundTransaction(RefundTransactionsRequest refundTransactionRequest) {
		paySkyRecipient.refundTransaction(refundTransactionRequest);
	}
}
