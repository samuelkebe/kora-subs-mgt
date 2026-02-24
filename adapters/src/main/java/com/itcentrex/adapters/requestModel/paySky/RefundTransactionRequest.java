package com.itcentrex.adapters.requestModel.paySky;
import com.itcentrex.domain.requests.RefundTransactionsRequest;
import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class RefundTransactionRequest {
	private String txnId;
	private String amount;
	private String amountTrxn;
	private Boolean isFromPOS;
	private Boolean isNaps;
	private Boolean isOoredoo;
	private Boolean isTabby;
	private Boolean isWebRequest;
	private Boolean isYalla;
	private String latitude;
	private String longitude;
	private String refNumber;
	private Long systemReference;
	private String merchantId;
	private String terminalId;
	public static RefundTransactionsRequest toDomain(RefundTransactionRequest request) {
		return new RefundTransactionsRequest.Builder()
				.txnId(request.getTxnId())
				.amount(request.getAmount())
				.amountTrxn(request.getAmountTrxn())
				.isFromPOS(request.getIsFromPOS())
				.isNaps(request.getIsNaps())
				.isOoredoo(request.getIsOoredoo())
				.isTabby(request.getIsTabby())
				.isWebRequest(request.getIsWebRequest())
				.isYalla(request.getIsYalla())
				.latitude(request.getLatitude())
				.longitude(request.getLongitude())
				.refNumber(request.getRefNumber())
				.systemReference(request.getSystemReference())
				.merchantId(request.getMerchantId())
				.terminalId(request.getTerminalId())
				.build();
	}}




