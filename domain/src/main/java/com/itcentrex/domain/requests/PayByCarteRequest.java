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
	//	private String CardAcceptorIDcode;
//	private String CardAcceptorTerminalID;
//	private String DateTimeLocalTrxn;
	private Boolean IsWebRequest;
	private Boolean ISFromPOS;
	private String ReturnURL;
	//	private String MerchantReference;
	private String InvoiceNo;
	private Boolean IsICNotify;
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

	public PayByCarteRequest() {
	}

	private PayByCarteRequest(Builder builder) {
		setPAN(builder.PAN);
		setInvoiceNo(builder.InvoiceNo);
		setDateExpiration(builder.DateExpiration);
		setCvv2(builder.cvv2);
		setCardHolderName(builder.CardHolderName);
		setAmountTrxn(builder.AmountTrxn);
		setCurrencyCodeTrxn(builder.CurrencyCodeTrxn);
		setMerchantId(builder.MerchantId);
		setTerminalId(builder.TerminalId);
		IsWebRequest = builder.IsWebRequest;
		setISFromPOS(builder.ISFromPOS);
		setReturnURL(builder.ReturnURL);
		IsICNotify = builder.IsICNotify;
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

	@Override
	public String toString() {
		return "PayByCarteRequest{" +
				"PAN='" + PAN + '\'' +
				", DateExpiration='" + DateExpiration + '\'' +
				", cvv2='" + cvv2 + '\'' +
				", CardHolderName='" + CardHolderName + '\'' +
				", AmountTrxn=" + AmountTrxn +
				", CurrencyCodeTrxn='" + CurrencyCodeTrxn + '\'' +
				", MerchantId='" + MerchantId + '\'' +
				", TerminalId='" + TerminalId + '\'' +
				", IsWebRequest=" + IsWebRequest +
				", ISFromPOS=" + ISFromPOS +
				", ReturnURL='" + ReturnURL + '\'' +
				", InvoiceNo='" + InvoiceNo + '\'' +
				", IsICNotify=" + IsICNotify +
				'}';
	}

	public static final class Builder {
		private String PAN;
		private String InvoiceNo;
		private String DateExpiration;
		private String cvv2;
		private String CardHolderName;
		private Integer AmountTrxn;
		private String CurrencyCodeTrxn;
		private String MerchantId;
		private String TerminalId;
		private Boolean IsWebRequest;
		private Boolean ISFromPOS;
		private String ReturnURL;
		private Boolean IsICNotify;

		public Builder() {
		}

		public static Builder builder() {
			return new Builder();
		}

		public Builder PAN(String PAN) {
			this.PAN = PAN;
			return this;
		}

		public Builder InvoiceNo(String InvoiceNo) {
			this.InvoiceNo = InvoiceNo;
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

		public Builder IsICNotify(Boolean IsICNotify) {
			this.IsICNotify = IsICNotify;
			return this;
		}

		public PayByCarteRequest build() {
			return new PayByCarteRequest(this);
		}
	}
}
