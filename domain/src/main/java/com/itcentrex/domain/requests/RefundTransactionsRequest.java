package com.itcentrex.domain.requests;

public class RefundTransactionsRequest {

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

	public RefundTransactionsRequest() {
	}

	private RefundTransactionsRequest(Builder builder) {
		setTxnId(builder.txnId);
		setAmount(builder.amount);
		setAmountTrxn(builder.amountTrxn);
		isFromPOS = builder.isFromPOS;
		isNaps = builder.isNaps;
		isOoredoo = builder.isOoredoo;
		isTabby = builder.isTabby;
		isWebRequest = builder.isWebRequest;
		isYalla = builder.isYalla;
		setLatitude(builder.latitude);
		setLongitude(builder.longitude);
		setRefNumber(builder.refNumber);
		setSystemReference(builder.systemReference);
		setMerchantId(builder.merchantId);
		setTerminalId(builder.terminalId);
	}

	public String getTxnId() {
		return txnId;
	}

	public void setTxnId(String txnId) {
		this.txnId = txnId;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getAmountTrxn() {
		return amountTrxn;
	}

	public void setAmountTrxn(String amountTrxn) {
		this.amountTrxn = amountTrxn;
	}

	public Boolean getFromPOS() {
		return isFromPOS;
	}

	public void setFromPOS(Boolean fromPOS) {
		isFromPOS = fromPOS;
	}

	public Boolean getNaps() {
		return isNaps;
	}

	public void setNaps(Boolean naps) {
		isNaps = naps;
	}

	public Boolean getOoredoo() {
		return isOoredoo;
	}

	public void setOoredoo(Boolean ooredoo) {
		isOoredoo = ooredoo;
	}

	public Boolean getTabby() {
		return isTabby;
	}

	public void setTabby(Boolean tabby) {
		isTabby = tabby;
	}

	public Boolean getWebRequest() {
		return isWebRequest;
	}

	public void setWebRequest(Boolean webRequest) {
		isWebRequest = webRequest;
	}

	public Boolean getYalla() {
		return isYalla;
	}

	public void setYalla(Boolean yalla) {
		isYalla = yalla;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getRefNumber() {
		return refNumber;
	}

	public void setRefNumber(String refNumber) {
		this.refNumber = refNumber;
	}

	public Long getSystemReference() {
		return systemReference;
	}

	public void setSystemReference(Long systemReference) {
		this.systemReference = systemReference;
	}

	public String getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}

	public String getTerminalId() {
		return terminalId;
	}

	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
	}

	public static final class Builder {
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

		public Builder() {
		}

		public Builder txnId(String val) {
			txnId = val;
			return this;
		}

		public Builder amount(String val) {
			amount = val;
			return this;
		}

		public Builder amountTrxn(String val) {
			amountTrxn = val;
			return this;
		}

		public Builder isFromPOS(Boolean val) {
			isFromPOS = val;
			return this;
		}

		public Builder isNaps(Boolean val) {
			isNaps = val;
			return this;
		}

		public Builder isOoredoo(Boolean val) {
			isOoredoo = val;
			return this;
		}

		public Builder isTabby(Boolean val) {
			isTabby = val;
			return this;
		}

		public Builder isWebRequest(Boolean val) {
			isWebRequest = val;
			return this;
		}

		public Builder isYalla(Boolean val) {
			isYalla = val;
			return this;
		}

		public Builder latitude(String val) {
			latitude = val;
			return this;
		}

		public Builder longitude(String val) {
			longitude = val;
			return this;
		}

		public Builder refNumber(String val) {
			refNumber = val;
			return this;
		}

		public Builder systemReference(Long val) {
			systemReference = val;
			return this;
		}

		public Builder merchantId(String val) {
			merchantId = val;
			return this;
		}

		public Builder terminalId(String val) {
			terminalId = val;
			return this;
		}

		public RefundTransactionsRequest build() {
			return new RefundTransactionsRequest(this);
		}
	}
}
