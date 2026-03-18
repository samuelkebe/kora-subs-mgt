package com.itcentrex.adapters.requestModel.paySky;

import com.itcentrex.domain.requests.PayByCarteRequest;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class PayByCardRequest {
	private String pan;
	private String dateExpiration;
	private String cvv2;
	private String cardHolderName;
	private Integer amountTrxn;
	//	private String CurrencyCodeTrxn;
	private String merchantId;
	private String terminalId;
//	private String CardAcceptorIDcode;
//	private String CardAcceptorTerminalID;
//	private String DateTimeLocalTrxn;
//	private Boolean IsWebRequest;
//	private Boolean ISFromPOS;
//	private String ReturnURL;
//	private String MerchantReference;
//	private String InvoiceNo;
//	private Boolean IsICNotify;
//	private Integer TipAmount;
//	private Integer FeeAmount;
//	private String email;
//	private String MobileNo;
//	private String OrderId;
//	private String OrderKey;
//	private Boolean Disable3DS;
//	private String ThreeDSTxnId;
//	private String ThreeDSResponseData;
//	private Boolean IsPayByPoint;
//	private String ApplePayPaymentToken;
//	private Boolean IsSaveCard;
//	private String TokenCustomerId;
//	private Integer TokenCardId;
//	private Boolean IsNAPSPay;
//	private Boolean IsOoredooMoney;
//	private Boolean IsTopup;
//	private String Latitude;
//	private String Longitude;

	public static PayByCarteRequest toDomain(PayByCardRequest request) {
		return new PayByCarteRequest.Builder()
				.PAN(request.getPan())
				.DateExpiration(request.getDateExpiration())
				.cvv2(request.getCvv2())
				.CardHolderName(request.getCardHolderName())
				.AmountTrxn(request.getAmountTrxn())
//				 .CurrencyCodeTrxn(request.getCurrencyCodeTrxn())
				.MerchantId(request.getMerchantId())
				.TerminalId(request.getTerminalId())
//				 .CardAcceptorIDcode(request.getCardAcceptorIDcode())
//				 .CardAcceptorTerminalID(request.getCardAcceptorTerminalID())
//				 .DateTimeLocalTrxn(request.getDateTimeLocalTrxn())
//				 .IsWebRequest(request.getIsWebRequest())
//				 .ISFromPOS(request.getISFromPOS())
//				 .ReturnURL(request.getReturnURL())
//				 .MerchantReference(request.getMerchantReference())
//				 .InvoiceNo(request.getInvoiceNo())
//				 .IsICNotify(request.getIsICNotify())
//				 .TipAmount(request.getTipAmount())
//				 .FeeAmount(request.getFeeAmount())
//				 .email(request.getEmail())
//				 .MobileNo(request.getMobileNo())
//				 .OrderId(request.getOrderId())
//				 .OrderKey(request.getOrderKey())
//				 .Disable3DS(request.getDisable3DS())
//				 .ThreeDSTxnId(request.getThreeDSTxnId())
//				 .ThreeDSResponseData(request.getThreeDSResponseData())
//				 .IsPayByPoint(request.getIsPayByPoint())
//				 .ApplePayPaymentToken(request.getApplePayPaymentToken())
//				 .IsSaveCard(request.getIsSaveCard())
//				 .TokenCustomerId(request.getTokenCustomerId())
//				 .TokenCardId(request.getTokenCardId())
//				 .IsNAPSPay(request.getIsNAPSPay())
//				 .IsOoredooMoney(request.getIsOoredooMoney())
//				 .IsTopup(request.getIsTopup())
//				 .Latitude(request.getLatitude())
//				 .Longitude(request.getLongitude())
				.build();
	}
}


