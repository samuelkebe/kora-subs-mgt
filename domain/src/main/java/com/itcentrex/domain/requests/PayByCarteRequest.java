package com.itcentrex.domain.requests;

public class PayByCarteRequest {
	private String PAN;
	private String DateExpiration;
	private String cvv2;
	private String CardHolderName;
	private Integer AmountTrxn;
	private String CurrencyCodeTrxn;
	private String MerchantId;
	private String TerminalId;
	private String CardAcceptorIDcode;
	private String CardAcceptorTerminalID;
	private String DateTimeLocalTrxn;
	private Boolean IsWebRequest;
	private Boolean ISFromPOS;
	private String ReturnURL;
	private String MerchantReference;
	private String InvoiceNo;
	private Boolean IsICNotify;
	private Integer TipAmount;
	private Integer FeeAmount;
	private String email;
	private String MobileNo;
	private String OrderId;
	private String OrderKey;
	private Boolean Disable3DS;
	private String ThreeDSTxnId;
	private String ThreeDSResponseData;
	private Boolean IsPayByPoint;
	private String ApplePayPaymentToken;
	private Boolean IsSaveCard;
	private String TokenCustomerId;
	private Integer TokenCardId;
	private Boolean IsNAPSPay;
	private Boolean IsOoredooMoney;
	private Boolean IsTopup;
	private String Latitude;
	private String Longitude;

	public PayByCarteRequest() {
	}

	private PayByCarteRequest(Builder builder) {
		setDateExpiration(builder.DateExpiration);
		setCvv2(builder.cvv2);
		setPAN(builder.PAN);
		setCardHolderName(builder.CardHolderName);
		setAmountTrxn(builder.AmountTrxn);
		setCurrencyCodeTrxn(builder.CurrencyCodeTrxn);
		setMerchantId(builder.MerchantId);
		setTerminalId(builder.TerminalId);
		setCardAcceptorIDcode(builder.CardAcceptorIDcode);
		setCardAcceptorTerminalID(builder.CardAcceptorTerminalID);
		setDateTimeLocalTrxn(builder.DateTimeLocalTrxn);
		IsWebRequest = builder.IsWebRequest;
		setISFromPOS(builder.ISFromPOS);
		setReturnURL(builder.ReturnURL);
		setMerchantReference(builder.MerchantReference);
		setInvoiceNo(builder.InvoiceNo);
		IsICNotify = builder.IsICNotify;
		setTipAmount(builder.TipAmount);
		setFeeAmount(builder.FeeAmount);
		setEmail(builder.email);
		setMobileNo(builder.MobileNo);
		setOrderId(builder.OrderId);
		setOrderKey(builder.OrderKey);
		setDisable3DS(builder.Disable3DS);
		setThreeDSTxnId(builder.ThreeDSTxnId);
		setThreeDSResponseData(builder.ThreeDSResponseData);
		IsPayByPoint = builder.IsPayByPoint;
		setApplePayPaymentToken(builder.ApplePayPaymentToken);
		IsSaveCard = builder.IsSaveCard;
		setTokenCustomerId(builder.TokenCustomerId);
		setTokenCardId(builder.TokenCardId);
		IsNAPSPay = builder.IsNAPSPay;
		IsOoredooMoney = builder.IsOoredooMoney;
		IsTopup = builder.IsTopup;
		setLatitude(builder.Latitude);
		setLongitude(builder.Longitude);
	}

	public String getPAN() {
		return PAN;
	}

	public void setPAN(String PAN) {
		this.PAN = PAN;
	}

	public String getDateExpiration() {
		return DateExpiration;
	}

	public void setDateExpiration(String dateExpiration) {
		DateExpiration = dateExpiration;
	}

	public String getCvv2() {
		return cvv2;
	}

	public void setCvv2(String cvv2) {
		this.cvv2 = cvv2;
	}

	public String getCardHolderName() {
		return CardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		CardHolderName = cardHolderName;
	}

	public Integer getAmountTrxn() {
		return AmountTrxn;
	}

	public void setAmountTrxn(Integer amountTrxn) {
		AmountTrxn = amountTrxn;
	}

	public String getCurrencyCodeTrxn() {
		return CurrencyCodeTrxn;
	}

	public void setCurrencyCodeTrxn(String currencyCodeTrxn) {
		CurrencyCodeTrxn = currencyCodeTrxn;
	}

	public String getMerchantId() {
		return MerchantId;
	}

	public void setMerchantId(String merchantId) {
		MerchantId = merchantId;
	}

	public String getTerminalId() {
		return TerminalId;
	}

	public void setTerminalId(String terminalId) {
		TerminalId = terminalId;
	}

	public String getCardAcceptorIDcode() {
		return CardAcceptorIDcode;
	}

	public void setCardAcceptorIDcode(String cardAcceptorIDcode) {
		CardAcceptorIDcode = cardAcceptorIDcode;
	}

	public String getCardAcceptorTerminalID() {
		return CardAcceptorTerminalID;
	}

	public void setCardAcceptorTerminalID(String cardAcceptorTerminalID) {
		CardAcceptorTerminalID = cardAcceptorTerminalID;
	}

	public String getDateTimeLocalTrxn() {
		return DateTimeLocalTrxn;
	}

	public void setDateTimeLocalTrxn(String dateTimeLocalTrxn) {
		DateTimeLocalTrxn = dateTimeLocalTrxn;
	}

	public Boolean getWebRequest() {
		return IsWebRequest;
	}

	public void setWebRequest(Boolean webRequest) {
		IsWebRequest = webRequest;
	}

	public Boolean getISFromPOS() {
		return ISFromPOS;
	}

	public void setISFromPOS(Boolean ISFromPOS) {
		this.ISFromPOS = ISFromPOS;
	}

	public String getReturnURL() {
		return ReturnURL;
	}

	public void setReturnURL(String returnURL) {
		ReturnURL = returnURL;
	}

	public String getMerchantReference() {
		return MerchantReference;
	}

	public void setMerchantReference(String merchantReference) {
		MerchantReference = merchantReference;
	}

	public String getInvoiceNo() {
		return InvoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		InvoiceNo = invoiceNo;
	}

	public Boolean getICNotify() {
		return IsICNotify;
	}

	public void setICNotify(Boolean ICNotify) {
		IsICNotify = ICNotify;
	}

	public Integer getTipAmount() {
		return TipAmount;
	}

	public void setTipAmount(Integer tipAmount) {
		TipAmount = tipAmount;
	}

	public Integer getFeeAmount() {
		return FeeAmount;
	}

	public void setFeeAmount(Integer feeAmount) {
		FeeAmount = feeAmount;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNo() {
		return MobileNo;
	}

	public void setMobileNo(String mobileNo) {
		MobileNo = mobileNo;
	}

	public String getOrderId() {
		return OrderId;
	}

	public void setOrderId(String orderId) {
		OrderId = orderId;
	}

	public String getOrderKey() {
		return OrderKey;
	}

	public void setOrderKey(String orderKey) {
		OrderKey = orderKey;
	}

	public Boolean getDisable3DS() {
		return Disable3DS;
	}

	public void setDisable3DS(Boolean disable3DS) {
		Disable3DS = disable3DS;
	}

	public String getThreeDSTxnId() {
		return ThreeDSTxnId;
	}

	public void setThreeDSTxnId(String threeDSTxnId) {
		ThreeDSTxnId = threeDSTxnId;
	}

	public String getThreeDSResponseData() {
		return ThreeDSResponseData;
	}

	public void setThreeDSResponseData(String threeDSResponseData) {
		ThreeDSResponseData = threeDSResponseData;
	}

	public Boolean getPayByPoint() {
		return IsPayByPoint;
	}

	public void setPayByPoint(Boolean payByPoint) {
		IsPayByPoint = payByPoint;
	}

	public String getApplePayPaymentToken() {
		return ApplePayPaymentToken;
	}

	public void setApplePayPaymentToken(String applePayPaymentToken) {
		ApplePayPaymentToken = applePayPaymentToken;
	}

	public Boolean getSaveCard() {
		return IsSaveCard;
	}

	public void setSaveCard(Boolean saveCard) {
		IsSaveCard = saveCard;
	}

	public String getTokenCustomerId() {
		return TokenCustomerId;
	}

	public void setTokenCustomerId(String tokenCustomerId) {
		TokenCustomerId = tokenCustomerId;
	}

	public Integer getTokenCardId() {
		return TokenCardId;
	}

	public void setTokenCardId(Integer tokenCardId) {
		TokenCardId = tokenCardId;
	}

	public Boolean getNAPSPay() {
		return IsNAPSPay;
	}

	public void setNAPSPay(Boolean NAPSPay) {
		IsNAPSPay = NAPSPay;
	}

	public Boolean getOoredooMoney() {
		return IsOoredooMoney;
	}

	public void setOoredooMoney(Boolean ooredooMoney) {
		IsOoredooMoney = ooredooMoney;
	}

	public Boolean getTopup() {
		return IsTopup;
	}

	public void setTopup(Boolean topup) {
		IsTopup = topup;
	}

	public String getLatitude() {
		return Latitude;
	}

	public void setLatitude(String latitude) {
		Latitude = latitude;
	}

	public String getLongitude() {
		return Longitude;
	}

	public void setLongitude(String longitude) {
		Longitude = longitude;
	}


	public static final class Builder {
		private String DateExpiration;
		private String PAN;
		private String cvv2;
		private String CardHolderName;
		private Integer AmountTrxn;
		private String CurrencyCodeTrxn;
		private String MerchantId;
		private String TerminalId;
		private String CardAcceptorIDcode;
		private String CardAcceptorTerminalID;
		private String DateTimeLocalTrxn;
		private Boolean IsWebRequest;
		private Boolean ISFromPOS;
		private String ReturnURL;
		private String MerchantReference;
		private String InvoiceNo;
		private Boolean IsICNotify;
		private Integer TipAmount;
		private Integer FeeAmount;
		private String email;
		private String MobileNo;
		private String OrderId;
		private String OrderKey;
		private Boolean Disable3DS;
		private String ThreeDSTxnId;
		private String ThreeDSResponseData;
		private Boolean IsPayByPoint;
		private String ApplePayPaymentToken;
		private Boolean IsSaveCard;
		private String TokenCustomerId;
		private Integer TokenCardId;
		private Boolean IsNAPSPay;
		private Boolean IsOoredooMoney;
		private Boolean IsTopup;
		private String Latitude;
		private String Longitude;

		public Builder() {
		}

		public Builder PAN(String PAN) {
			this.PAN = PAN;
			return this;
		}

		public Builder DateExpiration(String DateExpiration) {
			this.DateExpiration = DateExpiration;
			return this;
		}

		public Builder cvv2(String cvv2) {
			this.cvv2 = cvv2;
			return this;
		}

		public Builder CardHolderName(String CardHolderName) {
			this.CardHolderName = CardHolderName;
			return this;
		}

		public Builder AmountTrxn(Integer AmountTrxn) {
			this.AmountTrxn = AmountTrxn;
			return this;
		}

		public Builder CurrencyCodeTrxn(String CurrencyCodeTrxn) {
			this.CurrencyCodeTrxn = CurrencyCodeTrxn;
			return this;
		}

		public Builder MerchantId(String MerchantId) {
			this.MerchantId = MerchantId;
			return this;
		}

		public Builder TerminalId(String TerminalId) {
			this.TerminalId = TerminalId;
			return this;
		}

		public Builder CardAcceptorIDcode(String CardAcceptorIDcode) {
			this.CardAcceptorIDcode = CardAcceptorIDcode;
			return this;
		}

		public Builder CardAcceptorTerminalID(String CardAcceptorTerminalID) {
			this.CardAcceptorTerminalID = CardAcceptorTerminalID;
			return this;
		}

		public Builder DateTimeLocalTrxn(String DateTimeLocalTrxn) {
			this.DateTimeLocalTrxn = DateTimeLocalTrxn;
			return this;
		}

		public Builder IsWebRequest(Boolean IsWebRequest) {
			this.IsWebRequest = IsWebRequest;
			return this;
		}

		public Builder ISFromPOS(Boolean ISFromPOS) {
			this.ISFromPOS = ISFromPOS;
			return this;
		}

		public Builder ReturnURL(String ReturnURL) {
			this.ReturnURL = ReturnURL;
			return this;
		}

		public Builder MerchantReference(String MerchantReference) {
			this.MerchantReference = MerchantReference;
			return this;
		}

		public Builder InvoiceNo(String InvoiceNo) {
			this.InvoiceNo = InvoiceNo;
			return this;
		}

		public Builder IsICNotify(Boolean IsICNotify) {
			this.IsICNotify = IsICNotify;
			return this;
		}

		public Builder TipAmount(Integer TipAmount) {
			this.TipAmount = TipAmount;
			return this;
		}

		public Builder FeeAmount(Integer FeeAmount) {
			this.FeeAmount = FeeAmount;
			return this;
		}

		public Builder email(String email) {
			this.email = email;
			return this;
		}

		public Builder MobileNo(String MobileNo) {
			this.MobileNo = MobileNo;
			return this;
		}

		public Builder OrderId(String OrderId) {
			this.OrderId = OrderId;
			return this;
		}

		public Builder OrderKey(String OrderKey) {
			this.OrderKey = OrderKey;
			return this;
		}

		public Builder Disable3DS(Boolean Disable3DS) {
			this.Disable3DS = Disable3DS;
			return this;
		}

		public Builder ThreeDSTxnId(String ThreeDSTxnId) {
			this.ThreeDSTxnId = ThreeDSTxnId;
			return this;
		}

		public Builder ThreeDSResponseData(String ThreeDSResponseData) {
			this.ThreeDSResponseData = ThreeDSResponseData;
			return this;
		}

		public Builder IsPayByPoint(Boolean IsPayByPoint) {
			this.IsPayByPoint = IsPayByPoint;
			return this;
		}

		public Builder ApplePayPaymentToken(String ApplePayPaymentToken) {
			this.ApplePayPaymentToken = ApplePayPaymentToken;
			return this;
		}

		public Builder IsSaveCard(Boolean IsSaveCard) {
			this.IsSaveCard = IsSaveCard;
			return this;
		}

		public Builder TokenCustomerId(String TokenCustomerId) {
			this.TokenCustomerId = TokenCustomerId;
			return this;
		}

		public Builder TokenCardId(Integer TokenCardId) {
			this.TokenCardId = TokenCardId;
			return this;
		}

		public Builder IsNAPSPay(Boolean IsNAPSPay) {
			this.IsNAPSPay = IsNAPSPay;
			return this;
		}

		public Builder IsOoredooMoney(Boolean IsOoredooMoney) {
			this.IsOoredooMoney = IsOoredooMoney;
			return this;
		}

		public Builder IsTopup(Boolean IsTopup) {
			this.IsTopup = IsTopup;
			return this;
		}

		public Builder Latitude(String Latitude) {
			this.Latitude = Latitude;
			return this;
		}

		public Builder Longitude(String Longitude) {
			this.Longitude = Longitude;
			return this;
		}

		public PayByCarteRequest build() {
			return new PayByCarteRequest(this);
		}
	}
}
