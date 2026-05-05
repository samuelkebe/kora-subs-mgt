package com.itcentrex.domain.ports.driver;


import com.itcentrex.domain.requests.FilterTransactionsRequest;
import com.itcentrex.domain.requests.PayByCarteRequest;
import com.itcentrex.domain.requests.PayByQrRequest;
import com.itcentrex.domain.requests.RefundTransactionsRequest;
import com.itcentrex.domain.responses.FilterTransactionsResponse;
import com.itcentrex.domain.responses.PayByCardResponse;
import com.itcentrex.domain.responses.PayByQrResponse;
import com.itcentrex.domain.responses.RefundTransactionResponse;

public interface PaymentPortDriver {
	PayByCardResponse payByCard(PayByCarteRequest payByCardRequest);

	PayByQrResponse payByQr(PayByQrRequest payByQrRequest);

	RefundTransactionResponse refundTransaction(RefundTransactionsRequest refundTransactionRequest);
	FilterTransactionsResponse filterTransactions(FilterTransactionsRequest filterTransactionsRequest);
}
