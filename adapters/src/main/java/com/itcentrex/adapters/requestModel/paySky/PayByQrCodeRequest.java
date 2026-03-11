package com.itcentrex.adapters.requestModel.paySky;

import com.itcentrex.domain.requests.PayByQrRequest;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class PayByQrCodeRequest {
	private Integer amount;
	private Integer amountTrxn;
	private String currency;
	private String merchantId;
	private String terminalId;
	private String dateTimeLocalTrxn;


	public static PayByQrRequest toDomain(PayByQrCodeRequest request) {
		return new PayByQrRequest.Builder()
				.amount(request.getAmount())
				.amountTrxn(request.getAmountTrxn())
				.currency(request.getCurrency())
				.merchantId(request.getMerchantId())
				.terminalId(request.getTerminalId())
				.dateTimeLocalTrxn(request.getDateTimeLocalTrxn())
				.build();
	}}


