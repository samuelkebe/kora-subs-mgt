package com.itcentrex.domain.services;


import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.exceptions.BadRequestException;
import com.itcentrex.domain.ports.driver.PaymentPortDriver;
import com.itcentrex.domain.ports.driving.recipients.PaySkyRecipient;
import com.itcentrex.domain.requests.FilterTransactionsRequest;
import com.itcentrex.domain.requests.PayByCarteRequest;
import com.itcentrex.domain.requests.PayByQrRequest;
import com.itcentrex.domain.requests.RefundTransactionsRequest;
import com.itcentrex.domain.responses.FilterTransactionsResponse;
import com.itcentrex.domain.responses.PayByCardResponse;
import com.itcentrex.domain.responses.PayByQrResponse;
import com.itcentrex.domain.responses.RefundTransactionResponse;

@DomaineService
public class PaymentService implements PaymentPortDriver {

	private final PaySkyRecipient paySkyRecipient;

	public PaymentService(PaySkyRecipient paySkyRecipient) {
		this.paySkyRecipient = paySkyRecipient;
	}

	private static void checkPayByCarteRequest(PayByCarteRequest payByCarteRequest) {

		if (payByCarteRequest.getPAN() == null || payByCarteRequest.getPAN().isBlank()) {
			throw new BadRequestException("PAN is required");
		}

		if (payByCarteRequest.getCvv2() == null || payByCarteRequest.getCvv2().isBlank()) {
			throw new BadRequestException("CVV is required");
		}

		if (payByCarteRequest.getCardHolderName() == null || payByCarteRequest.getCardHolderName().isBlank()) {
			throw new BadRequestException("CardHolderName is required");
		}

		if (payByCarteRequest.getMerchantId() == null || payByCarteRequest.getMerchantId().isBlank()) {
			throw new BadRequestException("MerchantId is required");
		}

		if (payByCarteRequest.getTerminalId() == null || payByCarteRequest.getTerminalId().isBlank()) {
			throw new BadRequestException("TerminalId is required");
		}

		if (payByCarteRequest.getDateExpiration() == null || payByCarteRequest.getDateExpiration().isBlank()) {
			throw new BadRequestException("DateExpiration is required");
		}

		if (payByCarteRequest.getAmountTrxn() == null) {
			throw new BadRequestException("AmountTrxn is required");
		}
	}

	private static void checkPayByQrRequest(PayByQrRequest payByQrRequest) {

	}

	private static void buildPayByCarteRequest(PayByCarteRequest payByCardRequest) {
		payByCardRequest.setInvoiceNo("");
		payByCardRequest.setReturnURL("");
		payByCardRequest.setISFromPOS(false);
		payByCardRequest.setWebRequest(false);
		payByCardRequest.setICNotify(false);
		payByCardRequest.setCurrencyCodeTrxn("952");
	}

	@Override
	public PayByCardResponse payByCard(PayByCarteRequest payByCardRequest) {
		checkPayByCarteRequest(payByCardRequest);

		buildPayByCarteRequest(payByCardRequest);

		System.out.println("PayByCarteRequest ::::: " + payByCardRequest.toString());

		PayByCardResponse payByCardResponse = paySkyRecipient.payByCard(payByCardRequest);

		if (payByCardResponse != null && !payByCardResponse.getSuccess()) {

			System.out.println("PayByCarteRequest ::::: " + payByCardResponse.toString());

			String message = payByCardResponse.getMessage();
			throw new BadRequestException(message);
		}

		return payByCardResponse;
	}

	@Override
	public PayByQrResponse payByQr(PayByQrRequest payByQrRequest) {
		checkPayByQrRequest(payByQrRequest);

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

	@Override
	public FilterTransactionsResponse filterTransactions(FilterTransactionsRequest filterTransactionsRequest) {
		return paySkyRecipient.filterTransactions(filterTransactionsRequest);
	}
}
