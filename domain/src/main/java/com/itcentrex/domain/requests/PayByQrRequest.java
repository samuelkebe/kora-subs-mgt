package com.itcentrex.domain.requests;

public class PayByQrRequest {
	private Integer Amount;
	private Integer AmountTrxn;
	private String MerchantId;
	private String TerminalId;
	private String DateTimeLocalTrxn;
	private String Currency;
	private String Validity;
	private String BillNumber;
	private String ConsumerMobileNumber;
	private String StoreLabel;
	private String LoyaltyNumber;
	private String CustomerLabel;
	private String PurposeOfTransaction;
	private String MerchantReference;
	private String OrderId;
	private String TransactionReference;
	private Boolean Tip;
	private Boolean TahweelQR;
	private Boolean mVisaQR;
	private Integer ConvenienceFeeFixed;
	private Integer ConvenienceFeePercentage;
	private Integer MaxNumberOfPayment;
	private Boolean IsFromQRLink;
	private Boolean IsFromLightBox;
	private String BillsQRCodeJson;
	private Boolean PromptConsumerMobileNumber;
	private Boolean romptStoreLabel;
	private Boolean PromptLoyaltyNumber;
	private Boolean PromptCustomerLabel;
	private Boolean PromptPurposeOfTransaction;
	private Boolean PromptBillNumber;
	private String Latitude;
	private String Longitude;
	private Boolean IsNaps;
	private Boolean IsOoredoo;
	private Boolean IsTappy;
	private Boolean IsPayfort;
	private Boolean IsYalla;
	private Boolean IsQrLink;

	public PayByQrRequest() {
	}

	private PayByQrRequest(Builder builder) {
		setAmount(builder.Amount);
		setAmountTrxn(builder.AmountTrxn);
		setMerchantId(builder.MerchantId);
		setTerminalId(builder.TerminalId);
		setDateTimeLocalTrxn(builder.DateTimeLocalTrxn);
		setCurrency(builder.Currency);
		setValidity(builder.Validity);
		setBillNumber(builder.BillNumber);
		setConsumerMobileNumber(builder.ConsumerMobileNumber);
		setStoreLabel(builder.StoreLabel);
		setLoyaltyNumber(builder.LoyaltyNumber);
		setCustomerLabel(builder.CustomerLabel);
		setPurposeOfTransaction(builder.PurposeOfTransaction);
		setMerchantReference(builder.MerchantReference);
		setOrderId(builder.OrderId);
		setTransactionReference(builder.TransactionReference);
		setTip(builder.Tip);
		setTahweelQR(builder.TahweelQR);
		setmVisaQR(builder.mVisaQR);
		setConvenienceFeeFixed(builder.ConvenienceFeeFixed);
		setConvenienceFeePercentage(builder.ConvenienceFeePercentage);
		setMaxNumberOfPayment(builder.MaxNumberOfPayment);
		IsFromQRLink = builder.IsFromQRLink;
		IsFromLightBox = builder.IsFromLightBox;
		setBillsQRCodeJson(builder.BillsQRCodeJson);
		setPromptConsumerMobileNumber(builder.PromptConsumerMobileNumber);
		setRomptStoreLabel(builder.romptStoreLabel);
		setPromptLoyaltyNumber(builder.PromptLoyaltyNumber);
		setPromptCustomerLabel(builder.PromptCustomerLabel);
		setPromptPurposeOfTransaction(builder.PromptPurposeOfTransaction);
		setPromptBillNumber(builder.PromptBillNumber);
		setLatitude(builder.Latitude);
		setLongitude(builder.Longitude);
		IsNaps = builder.IsNaps;
		IsOoredoo = builder.IsOoredoo;
		IsTappy = builder.IsTappy;
		IsPayfort = builder.IsPayfort;
		IsYalla = builder.IsYalla;
		IsQrLink = builder.IsQrLink;
	}

	public Integer getAmount() {
		return Amount;
	}

	public void setAmount(Integer amount) {
		Amount = amount;
	}

	public Integer getAmountTrxn() {
		return AmountTrxn;
	}

	public void setAmountTrxn(Integer amountTrxn) {
		AmountTrxn = amountTrxn;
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

	public String getDateTimeLocalTrxn() {
		return DateTimeLocalTrxn;
	}

	public void setDateTimeLocalTrxn(String dateTimeLocalTrxn) {
		DateTimeLocalTrxn = dateTimeLocalTrxn;
	}

	public String getCurrency() {
		return Currency;
	}

	public void setCurrency(String currency) {
		Currency = currency;
	}

	public String getValidity() {
		return Validity;
	}

	public void setValidity(String validity) {
		Validity = validity;
	}

	public String getBillNumber() {
		return BillNumber;
	}

	public void setBillNumber(String billNumber) {
		BillNumber = billNumber;
	}

	public String getConsumerMobileNumber() {
		return ConsumerMobileNumber;
	}

	public void setConsumerMobileNumber(String consumerMobileNumber) {
		ConsumerMobileNumber = consumerMobileNumber;
	}

	public String getStoreLabel() {
		return StoreLabel;
	}

	public void setStoreLabel(String storeLabel) {
		StoreLabel = storeLabel;
	}

	public String getLoyaltyNumber() {
		return LoyaltyNumber;
	}

	public void setLoyaltyNumber(String loyaltyNumber) {
		LoyaltyNumber = loyaltyNumber;
	}

	public String getCustomerLabel() {
		return CustomerLabel;
	}

	public void setCustomerLabel(String customerLabel) {
		CustomerLabel = customerLabel;
	}

	public String getPurposeOfTransaction() {
		return PurposeOfTransaction;
	}

	public void setPurposeOfTransaction(String purposeOfTransaction) {
		PurposeOfTransaction = purposeOfTransaction;
	}

	public String getMerchantReference() {
		return MerchantReference;
	}

	public void setMerchantReference(String merchantReference) {
		MerchantReference = merchantReference;
	}

	public String getOrderId() {
		return OrderId;
	}

	public void setOrderId(String orderId) {
		OrderId = orderId;
	}

	public String getTransactionReference() {
		return TransactionReference;
	}

	public void setTransactionReference(String transactionReference) {
		TransactionReference = transactionReference;
	}

	public Boolean getTip() {
		return Tip;
	}

	public void setTip(Boolean tip) {
		Tip = tip;
	}

	public Boolean getTahweelQR() {
		return TahweelQR;
	}

	public void setTahweelQR(Boolean tahweelQR) {
		TahweelQR = tahweelQR;
	}

	public Boolean getmVisaQR() {
		return mVisaQR;
	}

	public void setmVisaQR(Boolean mVisaQR) {
		this.mVisaQR = mVisaQR;
	}

	public Integer getConvenienceFeeFixed() {
		return ConvenienceFeeFixed;
	}

	public void setConvenienceFeeFixed(Integer convenienceFeeFixed) {
		ConvenienceFeeFixed = convenienceFeeFixed;
	}

	public Integer getConvenienceFeePercentage() {
		return ConvenienceFeePercentage;
	}

	public void setConvenienceFeePercentage(Integer convenienceFeePercentage) {
		ConvenienceFeePercentage = convenienceFeePercentage;
	}

	public Integer getMaxNumberOfPayment() {
		return MaxNumberOfPayment;
	}

	public void setMaxNumberOfPayment(Integer maxNumberOfPayment) {
		MaxNumberOfPayment = maxNumberOfPayment;
	}

	public Boolean getFromQRLink() {
		return IsFromQRLink;
	}

	public void setFromQRLink(Boolean fromQRLink) {
		IsFromQRLink = fromQRLink;
	}

	public Boolean getFromLightBox() {
		return IsFromLightBox;
	}

	public void setFromLightBox(Boolean fromLightBox) {
		IsFromLightBox = fromLightBox;
	}

	public String getBillsQRCodeJson() {
		return BillsQRCodeJson;
	}

	public void setBillsQRCodeJson(String billsQRCodeJson) {
		BillsQRCodeJson = billsQRCodeJson;
	}

	public Boolean getPromptConsumerMobileNumber() {
		return PromptConsumerMobileNumber;
	}

	public void setPromptConsumerMobileNumber(Boolean promptConsumerMobileNumber) {
		PromptConsumerMobileNumber = promptConsumerMobileNumber;
	}

	public Boolean getRomptStoreLabel() {
		return romptStoreLabel;
	}

	public void setRomptStoreLabel(Boolean romptStoreLabel) {
		this.romptStoreLabel = romptStoreLabel;
	}

	public Boolean getPromptLoyaltyNumber() {
		return PromptLoyaltyNumber;
	}

	public void setPromptLoyaltyNumber(Boolean promptLoyaltyNumber) {
		PromptLoyaltyNumber = promptLoyaltyNumber;
	}

	public Boolean getPromptCustomerLabel() {
		return PromptCustomerLabel;
	}

	public void setPromptCustomerLabel(Boolean promptCustomerLabel) {
		PromptCustomerLabel = promptCustomerLabel;
	}

	public Boolean getPromptPurposeOfTransaction() {
		return PromptPurposeOfTransaction;
	}

	public void setPromptPurposeOfTransaction(Boolean promptPurposeOfTransaction) {
		PromptPurposeOfTransaction = promptPurposeOfTransaction;
	}

	public Boolean getPromptBillNumber() {
		return PromptBillNumber;
	}

	public void setPromptBillNumber(Boolean promptBillNumber) {
		PromptBillNumber = promptBillNumber;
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

	public Boolean getNaps() {
		return IsNaps;
	}

	public void setNaps(Boolean naps) {
		IsNaps = naps;
	}

	public Boolean getOoredoo() {
		return IsOoredoo;
	}

	public void setOoredoo(Boolean ooredoo) {
		IsOoredoo = ooredoo;
	}

	public Boolean getTappy() {
		return IsTappy;
	}

	public void setTappy(Boolean tappy) {
		IsTappy = tappy;
	}

	public Boolean getPayfort() {
		return IsPayfort;
	}

	public void setPayfort(Boolean payfort) {
		IsPayfort = payfort;
	}

	public Boolean getYalla() {
		return IsYalla;
	}

	public void setYalla(Boolean yalla) {
		IsYalla = yalla;
	}

	public Boolean getQrLink() {
		return IsQrLink;
	}

	public void setQrLink(Boolean qrLink) {
		IsQrLink = qrLink;
	}


	public static final class Builder {
		private Integer Amount;
		private Integer AmountTrxn;
		private String MerchantId;
		private String TerminalId;
		private String DateTimeLocalTrxn;
		private String Currency;
		private String Validity;
		private String BillNumber;
		private String ConsumerMobileNumber;
		private String StoreLabel;
		private String LoyaltyNumber;
		private String CustomerLabel;
		private String PurposeOfTransaction;
		private String MerchantReference;
		private String OrderId;
		private String TransactionReference;
		private Boolean Tip;
		private Boolean TahweelQR;
		private Boolean mVisaQR;
		private Integer ConvenienceFeeFixed;
		private Integer ConvenienceFeePercentage;
		private Integer MaxNumberOfPayment;
		private Boolean IsFromQRLink;
		private Boolean IsFromLightBox;
		private String BillsQRCodeJson;
		private Boolean PromptConsumerMobileNumber;
		private Boolean romptStoreLabel;
		private Boolean PromptLoyaltyNumber;
		private Boolean PromptCustomerLabel;
		private Boolean PromptPurposeOfTransaction;
		private Boolean PromptBillNumber;
		private String Latitude;
		private String Longitude;
		private Boolean IsNaps;
		private Boolean IsOoredoo;
		private Boolean IsTappy;
		private Boolean IsPayfort;
		private Boolean IsYalla;
		private Boolean IsQrLink;

		public Builder() {
		}

		public static Builder builder() {
			return new Builder();
		}

		public Builder Amount(Integer Amount) {
			this.Amount = Amount;
			return this;
		}

		public Builder AmountTrxn(Integer AmountTrxn) {
			this.AmountTrxn = AmountTrxn;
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

		public Builder DateTimeLocalTrxn(String DateTimeLocalTrxn) {
			this.DateTimeLocalTrxn = DateTimeLocalTrxn;
			return this;
		}

		public Builder Currency(String Currency) {
			this.Currency = Currency;
			return this;
		}

		public Builder Validity(String Validity) {
			this.Validity = Validity;
			return this;
		}

		public Builder BillNumber(String BillNumber) {
			this.BillNumber = BillNumber;
			return this;
		}

		public Builder ConsumerMobileNumber(String ConsumerMobileNumber) {
			this.ConsumerMobileNumber = ConsumerMobileNumber;
			return this;
		}

		public Builder StoreLabel(String StoreLabel) {
			this.StoreLabel = StoreLabel;
			return this;
		}

		public Builder LoyaltyNumber(String LoyaltyNumber) {
			this.LoyaltyNumber = LoyaltyNumber;
			return this;
		}

		public Builder CustomerLabel(String CustomerLabel) {
			this.CustomerLabel = CustomerLabel;
			return this;
		}

		public Builder PurposeOfTransaction(String PurposeOfTransaction) {
			this.PurposeOfTransaction = PurposeOfTransaction;
			return this;
		}

		public Builder MerchantReference(String MerchantReference) {
			this.MerchantReference = MerchantReference;
			return this;
		}

		public Builder OrderId(String OrderId) {
			this.OrderId = OrderId;
			return this;
		}

		public Builder TransactionReference(String TransactionReference) {
			this.TransactionReference = TransactionReference;
			return this;
		}

		public Builder Tip(Boolean Tip) {
			this.Tip = Tip;
			return this;
		}

		public Builder TahweelQR(Boolean TahweelQR) {
			this.TahweelQR = TahweelQR;
			return this;
		}

		public Builder mVisaQR(Boolean visaQR) {
			this.mVisaQR = visaQR;
			return this;
		}

		public Builder ConvenienceFeeFixed(Integer ConvenienceFeeFixed) {
			this.ConvenienceFeeFixed = ConvenienceFeeFixed;
			return this;
		}

		public Builder ConvenienceFeePercentage(Integer ConvenienceFeePercentage) {
			this.ConvenienceFeePercentage = ConvenienceFeePercentage;
			return this;
		}

		public Builder MaxNumberOfPayment(Integer MaxNumberOfPayment) {
			this.MaxNumberOfPayment = MaxNumberOfPayment;
			return this;
		}

		public Builder IsFromQRLink(Boolean IsFromQRLink) {
			this.IsFromQRLink = IsFromQRLink;
			return this;
		}

		public Builder IsFromLightBox(Boolean IsFromLightBox) {
			this.IsFromLightBox = IsFromLightBox;
			return this;
		}

		public Builder BillsQRCodeJson(String BillsQRCodeJson) {
			this.BillsQRCodeJson = BillsQRCodeJson;
			return this;
		}

		public Builder PromptConsumerMobileNumber(Boolean PromptConsumerMobileNumber) {
			this.PromptConsumerMobileNumber = PromptConsumerMobileNumber;
			return this;
		}

		public Builder romptStoreLabel(Boolean romptStoreLabel) {
			this.romptStoreLabel = romptStoreLabel;
			return this;
		}

		public Builder PromptLoyaltyNumber(Boolean PromptLoyaltyNumber) {
			this.PromptLoyaltyNumber = PromptLoyaltyNumber;
			return this;
		}

		public Builder PromptCustomerLabel(Boolean PromptCustomerLabel) {
			this.PromptCustomerLabel = PromptCustomerLabel;
			return this;
		}

		public Builder PromptPurposeOfTransaction(Boolean PromptPurposeOfTransaction) {
			this.PromptPurposeOfTransaction = PromptPurposeOfTransaction;
			return this;
		}

		public Builder PromptBillNumber(Boolean PromptBillNumber) {
			this.PromptBillNumber = PromptBillNumber;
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

		public Builder IsNaps(Boolean IsNaps) {
			this.IsNaps = IsNaps;
			return this;
		}

		public Builder IsOoredoo(Boolean IsOoredoo) {
			this.IsOoredoo = IsOoredoo;
			return this;
		}

		public Builder IsTappy(Boolean IsTappy) {
			this.IsTappy = IsTappy;
			return this;
		}

		public Builder IsPayfort(Boolean IsPayfort) {
			this.IsPayfort = IsPayfort;
			return this;
		}

		public Builder IsYalla(Boolean IsYalla) {
			this.IsYalla = IsYalla;
			return this;
		}

		public Builder IsQrLink(Boolean IsQrLink) {
			this.IsQrLink = IsQrLink;
			return this;
		}

		public PayByQrRequest build() {
			return new PayByQrRequest(this);
		}
	}
}
