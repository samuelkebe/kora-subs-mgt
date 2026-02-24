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
	private String merchantId;
	private String terminalId;
	private String dateTimeLocalTrxn;
	private String currency;
	private String validity;
	private String billNumber;
	private String consumerMobileNumber;
	private String storeLabel;
	private String loyaltyNumber;
	private String customerLabel;
	private String purposeOfTransaction;
	private String merchantReference;
	private String orderId;
	private String transactionReference;
	private Boolean tip;
	private Boolean tahweelQR;
	private Boolean mVisaQR;
	private Integer convenienceFeeFixed;
	private Integer convenienceFeePercentage;
	private Integer maxNumberOfPayment;
	private Boolean isFromQRLink;
	private Boolean isFromLightBox;
	private String billsQRCodeJson;
	private Boolean promptConsumerMobileNumber;
	private Boolean romptStoreLabel;
	private Boolean promptLoyaltyNumber;
	private Boolean promptCustomerLabel;
	private Boolean promptPurposeOfTransaction;
	private Boolean promptBillNumber;
	private String latitude;
	private String longitude;
	private Boolean isNaps;
	private Boolean isOoredoo;
	private Boolean isTappy;
	private Boolean isPayfort;
	private Boolean isYalla;
	private Boolean isQrLink;

	public static PayByQrRequest toDomain(PayByQrCodeRequest request) {
		return new PayByQrRequest.Builder()
				.Amount(request.getAmount())
				.AmountTrxn(request.getAmountTrxn())
				.MerchantId(request.getMerchantId())
				.TerminalId(request.getTerminalId())
				.DateTimeLocalTrxn(request.getDateTimeLocalTrxn())
				.Currency(request.getCurrency())
				.Validity(request.getValidity())
				.BillNumber(request.getBillNumber())
				.ConsumerMobileNumber(request.getConsumerMobileNumber())
				.StoreLabel(request.getStoreLabel())
				.LoyaltyNumber(request.getLoyaltyNumber())
				.CustomerLabel(request.getCustomerLabel())
				.PurposeOfTransaction(request.getPurposeOfTransaction())
				.MerchantReference(request.getMerchantReference())
				.OrderId(request.getOrderId())
				.TransactionReference(request.getTransactionReference())
				.Tip(request.getTip())
				.TahweelQR(request.getTahweelQR())
				.mVisaQR(request.getMVisaQR())
				.ConvenienceFeeFixed(request.getConvenienceFeeFixed())
				.ConvenienceFeePercentage(request.getConvenienceFeePercentage())
				.MaxNumberOfPayment(request.getMaxNumberOfPayment())
				.IsFromQRLink(request.getIsFromQRLink())
				.IsFromLightBox(request.getIsFromLightBox())
				.BillsQRCodeJson(request.getBillsQRCodeJson())
				.PromptConsumerMobileNumber(request.getPromptConsumerMobileNumber())
				.romptStoreLabel(request.getRomptStoreLabel())
				.PromptLoyaltyNumber(request.getPromptLoyaltyNumber())
				.PromptCustomerLabel(request.getPromptCustomerLabel())
				.PromptPurposeOfTransaction(request.getPromptPurposeOfTransaction())
				.PromptBillNumber(request.getPromptBillNumber())
				.Latitude(request.getLatitude())
				.Longitude(request.getLongitude())
				.IsNaps(request.getIsNaps())
				.IsOoredoo(request.getIsOoredoo())
				.IsTappy(request.getIsTappy())
				.IsPayfort(request.getIsPayfort())
				.IsYalla(request.getIsYalla())
				.IsQrLink(request.getIsQrLink())
				.build();
	}}


