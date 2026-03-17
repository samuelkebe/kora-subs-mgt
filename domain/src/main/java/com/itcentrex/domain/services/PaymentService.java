package com.itcentrex.domain.services;


import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.exceptions.BadRequestException;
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
		PayByCardResponse payByCardResponse = paySkyRecipient.payByCard(payByCardRequest);
		if (payByCardResponse != null && !payByCardResponse.getSuccess()) {
			String message = payByCardResponse.getMessage();
			throw new BadRequestException(message);
		}

		return payByCardResponse;
	}

	@Override
	public PayByQrResponse payByQr(PayByQrRequest payByQrRequest) {
		PayByQrResponse payByQrResponse = paySkyRecipient.payByQrCode(payByQrRequest);
//		if (payByQrResponse != null && !payByQrResponse.getSuccess()) {
//			String message = payByQrResponse.getMessage();
//			throw new BadRequestException(message);
//		}

		if (payByQrResponse != null && payByQrResponse.getUniversalQR() == null) {
			String message = payByQrResponse.getMessage();
			throw new BadRequestException("QR code not generated");
		}

		return payByQrResponse;
	}

	@Override
	public RefundTransactionResponse refundTransaction(RefundTransactionsRequest refundTransactionRequest) {
		return paySkyRecipient.refundTransaction(refundTransactionRequest);
	}
}
