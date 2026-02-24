package com.itcentrex.domain.responses;


public class RefundTransactionResponse {
	private Boolean success;
	private String message;
	private Integer statusCode;
	private Integer systemTnxId;
	private String actionCode;
	private String authCode;
	private String refNumber;
	private String txnDate;
	private String receiptNumber;
	private Integer systemReference;
	private String networkReference;
	private String externalTxnId;
	private String receiverAccountNumber;
	private String receiverName;
	private String receiverScheme;
	private String merchantReference;
	private Boolean isEnableRefund;
	private Integer DecimalFraction;
	private Boolean isYallaRefundPending;
	private String transactionId;
	private String referenceId;
	private String secureHashData;
	private String secureHash;


	public RefundTransactionResponse() {
	}

	private RefundTransactionResponse(Builder builder) {
		setSuccess(builder.success);
		setMessage(builder.message);
		setStatusCode(builder.statusCode);
		setSystemTnxId(builder.systemTnxId);
		setActionCode(builder.actionCode);
		setAuthCode(builder.authCode);
		setRefNumber(builder.refNumber);
		setTxnDate(builder.txnDate);
		setReceiptNumber(builder.receiptNumber);
		setSystemReference(builder.systemReference);
		setNetworkReference(builder.networkReference);
		setExternalTxnId(builder.externalTxnId);
		setReceiverAccountNumber(builder.receiverAccountNumber);
		setReceiverName(builder.receiverName);
		setReceiverScheme(builder.receiverScheme);
		setMerchantReference(builder.merchantReference);
		isEnableRefund = builder.isEnableRefund;
		setDecimalFraction(builder.DecimalFraction);
		isYallaRefundPending = builder.isYallaRefundPending;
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

	public Integer getSystemTnxId() {
		return systemTnxId;
	}

	public void setSystemTnxId(Integer systemTnxId) {
		this.systemTnxId = systemTnxId;
	}

	public String getActionCode() {
		return actionCode;
	}

	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}

	public String getAuthCode() {
		return authCode;
	}

	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

	public String getRefNumber() {
		return refNumber;
	}

	public void setRefNumber(String refNumber) {
		this.refNumber = refNumber;
	}

	public String getTxnDate() {
		return txnDate;
	}

	public void setTxnDate(String txnDate) {
		this.txnDate = txnDate;
	}

	public String getReceiptNumber() {
		return receiptNumber;
	}

	public void setReceiptNumber(String receiptNumber) {
		this.receiptNumber = receiptNumber;
	}

	public Integer getSystemReference() {
		return systemReference;
	}

	public void setSystemReference(Integer systemReference) {
		this.systemReference = systemReference;
	}

	public String getNetworkReference() {
		return networkReference;
	}

	public void setNetworkReference(String networkReference) {
		this.networkReference = networkReference;
	}

	public String getExternalTxnId() {
		return externalTxnId;
	}

	public void setExternalTxnId(String externalTxnId) {
		this.externalTxnId = externalTxnId;
	}

	public String getReceiverAccountNumber() {
		return receiverAccountNumber;
	}

	public void setReceiverAccountNumber(String receiverAccountNumber) {
		this.receiverAccountNumber = receiverAccountNumber;
	}

	public String getReceiverName() {
		return receiverName;
	}

	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}

	public String getReceiverScheme() {
		return receiverScheme;
	}

	public void setReceiverScheme(String receiverScheme) {
		this.receiverScheme = receiverScheme;
	}

	public String getMerchantReference() {
		return merchantReference;
	}

	public void setMerchantReference(String merchantReference) {
		this.merchantReference = merchantReference;
	}

	public Boolean getEnableRefund() {
		return isEnableRefund;
	}

	public void setEnableRefund(Boolean enableRefund) {
		isEnableRefund = enableRefund;
	}

	public Integer getDecimalFraction() {
		return DecimalFraction;
	}

	public void setDecimalFraction(Integer decimalFraction) {
		DecimalFraction = decimalFraction;
	}

	public Boolean getYallaRefundPending() {
		return isYallaRefundPending;
	}

	public void setYallaRefundPending(Boolean yallaRefundPending) {
		isYallaRefundPending = yallaRefundPending;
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
		private Integer systemTnxId;
		private String actionCode;
		private String authCode;
		private String refNumber;
		private String txnDate;
		private String receiptNumber;
		private Integer systemReference;
		private String networkReference;
		private String externalTxnId;
		private String receiverAccountNumber;
		private String receiverName;
		private String receiverScheme;
		private String merchantReference;
		private Boolean isEnableRefund;
		private Integer DecimalFraction;
		private Boolean isYallaRefundPending;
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

		public Builder systemTnxId(Integer systemTnxId) {
			this.systemTnxId = systemTnxId;
			return this;
		}

		public Builder actionCode(String actionCode) {
			this.actionCode = actionCode;
			return this;
		}

		public Builder authCode(String authCode) {
			this.authCode = authCode;
			return this;
		}

		public Builder refNumber(String refNumber) {
			this.refNumber = refNumber;
			return this;
		}

		public Builder txnDate(String txnDate) {
			this.txnDate = txnDate;
			return this;
		}

		public Builder receiptNumber(String receiptNumber) {
			this.receiptNumber = receiptNumber;
			return this;
		}

		public Builder systemReference(Integer systemReference) {
			this.systemReference = systemReference;
			return this;
		}

		public Builder networkReference(String networkReference) {
			this.networkReference = networkReference;
			return this;
		}

		public Builder externalTxnId(String externalTxnId) {
			this.externalTxnId = externalTxnId;
			return this;
		}

		public Builder receiverAccountNumber(String receiverAccountNumber) {
			this.receiverAccountNumber = receiverAccountNumber;
			return this;
		}

		public Builder receiverName(String receiverName) {
			this.receiverName = receiverName;
			return this;
		}

		public Builder receiverScheme(String receiverScheme) {
			this.receiverScheme = receiverScheme;
			return this;
		}

		public Builder merchantReference(String merchantReference) {
			this.merchantReference = merchantReference;
			return this;
		}

		public Builder isEnableRefund(Boolean isEnableRefund) {
			this.isEnableRefund = isEnableRefund;
			return this;
		}

		public Builder DecimalFraction(Integer DecimalFraction) {
			this.DecimalFraction = DecimalFraction;
			return this;
		}

		public Builder isYallaRefundPending(Boolean isYallaRefundPending) {
			this.isYallaRefundPending = isYallaRefundPending;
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

		public RefundTransactionResponse build() {
			return new RefundTransactionResponse(this);
		}
	}
}
