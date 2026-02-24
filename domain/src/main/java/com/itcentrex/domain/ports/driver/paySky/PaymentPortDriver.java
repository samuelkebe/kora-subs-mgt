package com.itcentrex.domain.ports.driver.paySky;


import com.itcentrex.domain.requests.PayByCarteRequest;
import com.itcentrex.domain.requests.PayByQrRequest;
import com.itcentrex.domain.requests.RefundTransactionsRequest;

public interface PaymentPortDriver {
	void payByCard(PayByCarteRequest payByCardRequest);

	void payByQr(PayByQrRequest payByQrRequest);

	void refundTransaction(RefundTransactionsRequest refundTransactionRequest);
}
