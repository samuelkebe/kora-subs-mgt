package com.itcentrex.adapters.ports.driver.facades;


import com.itcentrex.domain.ports.driver.paySky.PaymentPortDriver;
import com.itcentrex.domain.requests.PayByCarteRequest;
import com.itcentrex.domain.requests.PayByQrRequest;
import com.itcentrex.domain.requests.RefundTransactionsRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentFacade {

	@Autowired
	private PaymentPortDriver paymentPortDriver;

	public void payByCard(PayByCarteRequest payByCardRequest) {
		paymentPortDriver.payByCard(payByCardRequest);
	}

	public void payByQr(PayByQrRequest payByQrRequest) {
		paymentPortDriver.payByQr(payByQrRequest);
	}

	public void refundTransaction(RefundTransactionsRequest refundTransactionRequest) {
		paymentPortDriver.refundTransaction(refundTransactionRequest);
	}
}
