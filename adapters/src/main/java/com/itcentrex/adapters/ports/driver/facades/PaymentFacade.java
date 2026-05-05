package com.itcentrex.adapters.ports.driver.facades;


import com.itcentrex.domain.ports.driver.PaymentPortDriver;
import com.itcentrex.domain.requests.FilterTransactionsRequest;
import com.itcentrex.domain.requests.PayByCarteRequest;
import com.itcentrex.domain.requests.PayByQrRequest;
import com.itcentrex.domain.requests.RefundTransactionsRequest;
import com.itcentrex.domain.responses.FilterTransactionsResponse;
import com.itcentrex.domain.responses.PayByCardResponse;
import com.itcentrex.domain.responses.PayByQrResponse;
import com.itcentrex.domain.responses.RefundTransactionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentFacade {

	@Autowired
	private PaymentPortDriver paymentPortDriver;

	public PayByCardResponse payByCard(PayByCarteRequest payByCardRequest) {
		return paymentPortDriver.payByCard(payByCardRequest);
	}

	public PayByQrResponse payByQr(PayByQrRequest payByQrRequest) {
		return paymentPortDriver.payByQr(payByQrRequest);
	}

	public RefundTransactionResponse refundTransaction(RefundTransactionsRequest refundTransactionRequest) {
		return paymentPortDriver.refundTransaction(refundTransactionRequest);
	}
	public FilterTransactionsResponse filterTransactions(FilterTransactionsRequest filterTransactionsRequest) {
		return paymentPortDriver.filterTransactions(filterTransactionsRequest);
	}
}
