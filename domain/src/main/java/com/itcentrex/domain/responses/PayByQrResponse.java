package com.itcentrex.domain.responses;

public class PayByQrResponse {
	private Boolean success;
	private String message;
	private Integer statusCode;
	private String ISOQR;
	private String universalQR;
	private Integer txnId;
	private String txnDate;
	private String mName;
	private String merchantReference;
	private String validity;
	private Integer systemReference;
	private String receiverCountryId;
	private Boolean isTahweelQR;
	private Boolean ismVisaQR;
	private Boolean inactiveMerchantOrTerminal;
	private String resCode;
	private String transactionId;
	private String referenceId;
	private String secureHashData;
	private String secureHash;

	public PayByQrResponse() {
	}

	private PayByQrResponse(Builder builder) {
		setSuccess(builder.success);
		setMessage(builder.message);
		setStatusCode(builder.statusCode);
		setUniversalQR(builder.universalQR);
		setTxnId(builder.txnId);
		setTxnDate(builder.txnDate);
		setmName(builder.mName);
		setMerchantReference(builder.merchantReference);
		setValidity(builder.validity);
		setSystemReference(builder.systemReference);
		setReceiverCountryId(builder.receiverCountryId);
		isTahweelQR = builder.isTahweelQR;
		setIsmVisaQR(builder.ismVisaQR);
		setInactiveMerchantOrTerminal(builder.inactiveMerchantOrTerminal);
		setResCode(builder.resCode);
		setTransactionId(builder.transactionId);
		setReferenceId(builder.referenceId);
		setSecureHashData(builder.secureHashData);
		setSecureHash(builder.secureHash);
	}

	public Boolean getSuccess() {
		return success;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Integer getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(Integer statusCode) {
		this.statusCode = statusCode;
	}

	public String getISOQR() {
		return ISOQR;
	}

	public void setISOQR(String ISOQR) {
		this.ISOQR = ISOQR;
	}

	public String getUniversalQR() {
		return universalQR;
	}

	public void setUniversalQR(String universalQR) {
		this.universalQR = universalQR;
	}

	public Integer getTxnId() {
		return txnId;
	}

	public void setTxnId(Integer txnId) {
		this.txnId = txnId;
	}

	public String getTxnDate() {
		return txnDate;
	}

	public void setTxnDate(String txnDate) {
		this.txnDate = txnDate;
	}

	public String getmName() {
		return mName;
	}

	public void setmName(String mName) {
		this.mName = mName;
	}

	public String getMerchantReference() {
		return merchantReference;
	}

	public void setMerchantReference(String merchantReference) {
		this.merchantReference = merchantReference;
	}

	public String getValidity() {
		return validity;
	}

	public void setValidity(String validity) {
		this.validity = validity;
	}

	public Integer getSystemReference() {
		return systemReference;
	}

	public void setSystemReference(Integer systemReference) {
		this.systemReference = systemReference;
	}

	public String getReceiverCountryId() {
		return receiverCountryId;
	}

	public void setReceiverCountryId(String receiverCountryId) {
		this.receiverCountryId = receiverCountryId;
	}

	public Boolean getTahweelQR() {
		return isTahweelQR;
	}

	public void setTahweelQR(Boolean tahweelQR) {
		isTahweelQR = tahweelQR;
	}

	public Boolean getIsmVisaQR() {
		return ismVisaQR;
	}

	public void setIsmVisaQR(Boolean ismVisaQR) {
		this.ismVisaQR = ismVisaQR;
	}

	public Boolean getInactiveMerchantOrTerminal() {
		return inactiveMerchantOrTerminal;
	}

	public void setInactiveMerchantOrTerminal(Boolean inactiveMerchantOrTerminal) {
		this.inactiveMerchantOrTerminal = inactiveMerchantOrTerminal;
	}

	public String getResCode() {
		return resCode;
	}

	public void setResCode(String resCode) {
		this.resCode = resCode;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public String getSecureHashData() {
		return secureHashData;
	}

	public void setSecureHashData(String secureHashData) {
		this.secureHashData = secureHashData;
	}

	public String getSecureHash() {
		return secureHash;
	}

	public void setSecureHash(String secureHash) {
		this.secureHash = secureHash;
	}


	public static final class Builder {
		private Boolean success;
		private String message;
		private Integer statusCode;
		private String universalQR;
		private Integer txnId;
		private String txnDate;
		private String mName;
		private String merchantReference;
		private String validity;
		private Integer systemReference;
		private String receiverCountryId;
		private Boolean isTahweelQR;
		private Boolean ismVisaQR;
		private Boolean inactiveMerchantOrTerminal;
		private String resCode;
		private String transactionId;
		private String referenceId;
		private String secureHashData;
		private String secureHash;

		public Builder() {
		}

		public Builder success(Boolean success) {
			this.success = success;
			return this;
		}

		public Builder message(String message) {
			this.message = message;
			return this;
		}

		public Builder statusCode(Integer statusCode) {
			this.statusCode = statusCode;
			return this;
		}

		public Builder universalQR(String universalQR) {
			this.universalQR = universalQR;
			return this;
		}

		public Builder txnId(Integer txnId) {
			this.txnId = txnId;
			return this;
		}

		public Builder txnDate(String txnDate) {
			this.txnDate = txnDate;
			return this;
		}

		public Builder mName(String name) {
			this.mName = name;
			return this;
		}

		public Builder merchantReference(String merchantReference) {
			this.merchantReference = merchantReference;
			return this;
		}

		public Builder validity(String validity) {
			this.validity = validity;
			return this;
		}

		public Builder systemReference(Integer systemReference) {
			this.systemReference = systemReference;
			return this;
		}

		public Builder receiverCountryId(String receiverCountryId) {
			this.receiverCountryId = receiverCountryId;
			return this;
		}

		public Builder isTahweelQR(Boolean isTahweelQR) {
			this.isTahweelQR = isTahweelQR;
			return this;
		}

		public Builder ismVisaQR(Boolean ismVisaQR) {
			this.ismVisaQR = ismVisaQR;
			return this;
		}

		public Builder inactiveMerchantOrTerminal(Boolean inactiveMerchantOrTerminal) {
			this.inactiveMerchantOrTerminal = inactiveMerchantOrTerminal;
			return this;
		}

		public Builder resCode(String resCode) {
			this.resCode = resCode;
			return this;
		}

		public Builder transactionId(String transactionId) {
			this.transactionId = transactionId;
			return this;
		}

		public Builder referenceId(String referenceId) {
			this.referenceId = referenceId;
			return this;
		}

		public Builder secureHashData(String secureHashData) {
			this.secureHashData = secureHashData;
			return this;
		}

		public Builder secureHash(String secureHash) {
			this.secureHash = secureHash;
			return this;
		}

		public PayByQrResponse build() {
			return new PayByQrResponse(this);
		}
	}
}
