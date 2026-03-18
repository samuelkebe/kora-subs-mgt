package com.itcentrex.domain.responses;


import java.util.List;

public class PayByCardResponse {
	private Integer systemTxnId;
	private Boolean success;
	private String message;
	private Integer statusCode;
	private String actionCode;
	private String authCode;
	private String refNumber;
	private String transactionNo;
	private Integer systemReference;
	private String networkReference;
	private String txnDate;
	private String receiptNumber;
	private String receiverAccountNumber;
	private String receiverName;
	private String receiveScheme;
	private String merchantReference;
	private String mwMessage;
	private String mwActionCode;
	private Boolean challengeRequired;
	private String threeDSUrl;
	private String threeDSTxnId;
	private String acsUrl;
	private String paReq;
	private String returnURL;
	private String responseURL;
	private String gatewayType;
	private String paymentServerURL;
	private String orderNumber;
	private String directoryServerTransactionId;
	private String authenticationTransactionId;
	private String cyberSourceMerchantId;
	private String cyberSourceOrgUnitId;
	private String cyberSourceFingerPrintOrgId;
	private String cyberSourceFingerPrintReference;
	private String fingerPrintServerUrl;
	private String _3dHostCardinalJSUrl;
	private List<String> displayData;
	private String pointMessage;
	private Boolean pointSuccess;
	private Integer amountByPoint;
	private Integer amountWithoutPoint;
	private Boolean isSamsungPay;
	private Boolean isApplePay;
	private Boolean is3ds2;
	private Boolean isYalla;
	private String lbxCallBackSecureHash;
	private String lbxCallBackDate;
	private Boolean isTopupSuccess;
	private Integer invoiceVat;
	private List<String> services;
	private Integer invoiceAmount;
	private Integer invoiceFees;
	private Integer totalAmount;
	private String tokenCustomerId;
	private String tokenCard;
	private String transactionId;
	private String referenceId;
	private String secureHashData;
	private String secureHash;
	private Boolean isEnableRefund;
	private Boolean isYallaRefundPending;
	private Integer decimalFraction;

	public PayByCardResponse() {
	}

	private PayByCardResponse(Builder builder) {
		setSystemTxnId(builder.systemTxnId);
		setSuccess(builder.success);
		setMessage(builder.message);
		setStatusCode(builder.statusCode);
		setActionCode(builder.actionCode);
		setAuthCode(builder.authCode);
		setRefNumber(builder.refNumber);
		setTransactionNo(builder.transactionNo);
		setSystemReference(builder.systemReference);
		setNetworkReference(builder.networkReference);
		setTxnDate(builder.txnDate);
		setReceiptNumber(builder.receiptNumber);
		setReceiverAccountNumber(builder.receiverAccountNumber);
		setReceiverName(builder.receiverName);
		setReceiveScheme(builder.receiveScheme);
		setMerchantReference(builder.merchantReference);
		setMwMessage(builder.mwMessage);
		setMwActionCode(builder.mwActionCode);
		setChallengeRequired(builder.challengeRequired);
		setThreeDSUrl(builder.threeDSUrl);
		setThreeDSTxnId(builder.threeDSTxnId);
		setAcsUrl(builder.acsUrl);
		setPaReq(builder.paReq);
		setReturnURL(builder.returnURL);
		setResponseURL(builder.responseURL);
		setGatewayType(builder.gatewayType);
		setPaymentServerURL(builder.paymentServerURL);
		setOrderNumber(builder.orderNumber);
		setDirectoryServerTransactionId(builder.directoryServerTransactionId);
		setAuthenticationTransactionId(builder.authenticationTransactionId);
		setCyberSourceMerchantId(builder.cyberSourceMerchantId);
		setCyberSourceOrgUnitId(builder.cyberSourceOrgUnitId);
		setCyberSourceFingerPrintOrgId(builder.cyberSourceFingerPrintOrgId);
		setCyberSourceFingerPrintReference(builder.cyberSourceFingerPrintReference);
		setFingerPrintServerUrl(builder.fingerPrintServerUrl);
		set_3dHostCardinalJSUrl(builder._3dHostCardinalJSUrl);
		setDisplayData(builder.displayData);
		setPointMessage(builder.pointMessage);
		setPointSuccess(builder.pointSuccess);
		setAmountByPoint(builder.amountByPoint);
		setAmountWithoutPoint(builder.amountWithoutPoint);
		isSamsungPay = builder.isSamsungPay;
		isApplePay = builder.isApplePay;
		setIs3ds2(builder.is3ds2);
		isYalla = builder.isYalla;
		setLbxCallBackSecureHash(builder.lbxCallBackSecureHash);
		setLbxCallBackDate(builder.lbxCallBackDate);
		isTopupSuccess = builder.isTopupSuccess;
		setInvoiceVat(builder.invoiceVat);
		setServices(builder.services);
		setInvoiceAmount(builder.invoiceAmount);
		setInvoiceFees(builder.invoiceFees);
		setTotalAmount(builder.totalAmount);
		setTokenCustomerId(builder.tokenCustomerId);
		setTokenCard(builder.tokenCard);
		setTransactionId(builder.transactionId);
		setReferenceId(builder.referenceId);
		setSecureHashData(builder.secureHashData);
		setSecureHash(builder.secureHash);
		isEnableRefund = builder.isEnableRefund;
		isYallaRefundPending = builder.isYallaRefundPending;
		setDecimalFraction(builder.decimalFraction);
	}

	public Integer getSystemTxnId() {
		return systemTxnId;
	}

	public void setSystemTxnId(Integer systemTxnId) {
		this.systemTxnId = systemTxnId;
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

	public String getTransactionNo() {
		return transactionNo;
	}

	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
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

	public String getReceiveScheme() {
		return receiveScheme;
	}

	public void setReceiveScheme(String receiveScheme) {
		this.receiveScheme = receiveScheme;
	}

	public String getMerchantReference() {
		return merchantReference;
	}

	public void setMerchantReference(String merchantReference) {
		this.merchantReference = merchantReference;
	}

	public String getMwMessage() {
		return mwMessage;
	}

	public void setMwMessage(String mwMessage) {
		this.mwMessage = mwMessage;
	}

	public String getMwActionCode() {
		return mwActionCode;
	}

	public void setMwActionCode(String mwActionCode) {
		this.mwActionCode = mwActionCode;
	}

	public Boolean getChallengeRequired() {
		return challengeRequired;
	}

	public void setChallengeRequired(Boolean challengeRequired) {
		this.challengeRequired = challengeRequired;
	}

	public String getThreeDSUrl() {
		return threeDSUrl;
	}

	public void setThreeDSUrl(String threeDSUrl) {
		this.threeDSUrl = threeDSUrl;
	}

	public String getThreeDSTxnId() {
		return threeDSTxnId;
	}

	public void setThreeDSTxnId(String threeDSTxnId) {
		this.threeDSTxnId = threeDSTxnId;
	}

	public String getAcsUrl() {
		return acsUrl;
	}

	public void setAcsUrl(String acsUrl) {
		this.acsUrl = acsUrl;
	}

	public String getPaReq() {
		return paReq;
	}

	public void setPaReq(String paReq) {
		this.paReq = paReq;
	}

	public String getReturnURL() {
		return returnURL;
	}

	public void setReturnURL(String returnURL) {
		this.returnURL = returnURL;
	}

	public String getResponseURL() {
		return responseURL;
	}

	public void setResponseURL(String responseURL) {
		this.responseURL = responseURL;
	}

	public String getGatewayType() {
		return gatewayType;
	}

	public void setGatewayType(String gatewayType) {
		this.gatewayType = gatewayType;
	}

	public String getPaymentServerURL() {
		return paymentServerURL;
	}

	public void setPaymentServerURL(String paymentServerURL) {
		this.paymentServerURL = paymentServerURL;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public String getDirectoryServerTransactionId() {
		return directoryServerTransactionId;
	}

	public void setDirectoryServerTransactionId(String directoryServerTransactionId) {
		this.directoryServerTransactionId = directoryServerTransactionId;
	}

	public String getAuthenticationTransactionId() {
		return authenticationTransactionId;
	}

	public void setAuthenticationTransactionId(String authenticationTransactionId) {
		this.authenticationTransactionId = authenticationTransactionId;
	}

	public String getCyberSourceMerchantId() {
		return cyberSourceMerchantId;
	}

	public void setCyberSourceMerchantId(String cyberSourceMerchantId) {
		this.cyberSourceMerchantId = cyberSourceMerchantId;
	}

	public String getCyberSourceOrgUnitId() {
		return cyberSourceOrgUnitId;
	}

	public void setCyberSourceOrgUnitId(String cyberSourceOrgUnitId) {
		this.cyberSourceOrgUnitId = cyberSourceOrgUnitId;
	}

	public String getCyberSourceFingerPrintOrgId() {
		return cyberSourceFingerPrintOrgId;
	}

	public void setCyberSourceFingerPrintOrgId(String cyberSourceFingerPrintOrgId) {
		this.cyberSourceFingerPrintOrgId = cyberSourceFingerPrintOrgId;
	}

	public String getCyberSourceFingerPrintReference() {
		return cyberSourceFingerPrintReference;
	}

	public void setCyberSourceFingerPrintReference(String cyberSourceFingerPrintReference) {
		this.cyberSourceFingerPrintReference = cyberSourceFingerPrintReference;
	}

	public String getFingerPrintServerUrl() {
		return fingerPrintServerUrl;
	}

	public void setFingerPrintServerUrl(String fingerPrintServerUrl) {
		this.fingerPrintServerUrl = fingerPrintServerUrl;
	}

	public String get_3dHostCardinalJSUrl() {
		return _3dHostCardinalJSUrl;
	}

	public void set_3dHostCardinalJSUrl(String _3dHostCardinalJSUrl) {
		this._3dHostCardinalJSUrl = _3dHostCardinalJSUrl;
	}

	public List<String> getDisplayData() {
		return displayData;
	}

	public void setDisplayData(List<String> displayData) {
		this.displayData = displayData;
	}

	public String getPointMessage() {
		return pointMessage;
	}

	public void setPointMessage(String pointMessage) {
		this.pointMessage = pointMessage;
	}

	public Boolean getPointSuccess() {
		return pointSuccess;
	}

	public void setPointSuccess(Boolean pointSuccess) {
		this.pointSuccess = pointSuccess;
	}

	public Integer getAmountByPoint() {
		return amountByPoint;
	}

	public void setAmountByPoint(Integer amountByPoint) {
		this.amountByPoint = amountByPoint;
	}

	public Integer getAmountWithoutPoint() {
		return amountWithoutPoint;
	}

	public void setAmountWithoutPoint(Integer amountWithoutPoint) {
		this.amountWithoutPoint = amountWithoutPoint;
	}

	public Boolean getSamsungPay() {
		return isSamsungPay;
	}

	public void setSamsungPay(Boolean samsungPay) {
		isSamsungPay = samsungPay;
	}

	public Boolean getApplePay() {
		return isApplePay;
	}

	public void setApplePay(Boolean applePay) {
		isApplePay = applePay;
	}

	public Boolean getIs3ds2() {
		return is3ds2;
	}

	public void setIs3ds2(Boolean is3ds2) {
		this.is3ds2 = is3ds2;
	}

	public Boolean getYalla() {
		return isYalla;
	}

	public void setYalla(Boolean yalla) {
		isYalla = yalla;
	}

	public String getLbxCallBackSecureHash() {
		return lbxCallBackSecureHash;
	}

	public void setLbxCallBackSecureHash(String lbxCallBackSecureHash) {
		this.lbxCallBackSecureHash = lbxCallBackSecureHash;
	}

	public String getLbxCallBackDate() {
		return lbxCallBackDate;
	}

	public void setLbxCallBackDate(String lbxCallBackDate) {
		this.lbxCallBackDate = lbxCallBackDate;
	}

	public Boolean getTopupSuccess() {
		return isTopupSuccess;
	}

	public void setTopupSuccess(Boolean topupSuccess) {
		isTopupSuccess = topupSuccess;
	}

	public Integer getInvoiceVat() {
		return invoiceVat;
	}

	public void setInvoiceVat(Integer invoiceVat) {
		this.invoiceVat = invoiceVat;
	}

	public List<String> getServices() {
		return services;
	}

	public void setServices(List<String> services) {
		this.services = services;
	}

	public Integer getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(Integer invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public Integer getInvoiceFees() {
		return invoiceFees;
	}

	public void setInvoiceFees(Integer invoiceFees) {
		this.invoiceFees = invoiceFees;
	}

	public Integer getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Integer totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getTokenCustomerId() {
		return tokenCustomerId;
	}

	public void setTokenCustomerId(String tokenCustomerId) {
		this.tokenCustomerId = tokenCustomerId;
	}

	public String getTokenCard() {
		return tokenCard;
	}

	public void setTokenCard(String tokenCard) {
		this.tokenCard = tokenCard;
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

	public Boolean getEnableRefund() {
		return isEnableRefund;
	}

	public void setEnableRefund(Boolean enableRefund) {
		isEnableRefund = enableRefund;
	}

	public Boolean getYallaRefundPending() {
		return isYallaRefundPending;
	}

	public void setYallaRefundPending(Boolean yallaRefundPending) {
		isYallaRefundPending = yallaRefundPending;
	}

	public Integer getDecimalFraction() {
		return decimalFraction;
	}

	public void setDecimalFraction(Integer decimalFraction) {
		this.decimalFraction = decimalFraction;
	}

	@Override
	public String toString() {
		return "PayByCardResponse{" +
				"systemTxnId=" + systemTxnId +
				", success=" + success +
				", message='" + message + '\'' +
				", statusCode=" + statusCode +
				", actionCode='" + actionCode + '\'' +
				", authCode='" + authCode + '\'' +
				", refNumber='" + refNumber + '\'' +
				", transactionNo='" + transactionNo + '\'' +
				", systemReference=" + systemReference +
				", networkReference='" + networkReference + '\'' +
				", txnDate='" + txnDate + '\'' +
				", receiptNumber='" + receiptNumber + '\'' +
				", receiverAccountNumber='" + receiverAccountNumber + '\'' +
				", receiverName='" + receiverName + '\'' +
				", receiveScheme='" + receiveScheme + '\'' +
				", merchantReference='" + merchantReference + '\'' +
				", mwMessage='" + mwMessage + '\'' +
				", mwActionCode='" + mwActionCode + '\'' +
				", challengeRequired=" + challengeRequired +
				", threeDSUrl='" + threeDSUrl + '\'' +
				", threeDSTxnId='" + threeDSTxnId + '\'' +
				", acsUrl='" + acsUrl + '\'' +
				", paReq='" + paReq + '\'' +
				", returnURL='" + returnURL + '\'' +
				", responseURL='" + responseURL + '\'' +
				", gatewayType='" + gatewayType + '\'' +
				", paymentServerURL='" + paymentServerURL + '\'' +
				", orderNumber='" + orderNumber + '\'' +
				", directoryServerTransactionId='" + directoryServerTransactionId + '\'' +
				", authenticationTransactionId='" + authenticationTransactionId + '\'' +
				", cyberSourceMerchantId='" + cyberSourceMerchantId + '\'' +
				", cyberSourceOrgUnitId='" + cyberSourceOrgUnitId + '\'' +
				", cyberSourceFingerPrintOrgId='" + cyberSourceFingerPrintOrgId + '\'' +
				", cyberSourceFingerPrintReference='" + cyberSourceFingerPrintReference + '\'' +
				", fingerPrintServerUrl='" + fingerPrintServerUrl + '\'' +
				", _3dHostCardinalJSUrl='" + _3dHostCardinalJSUrl + '\'' +
				", displayData=" + displayData +
				", pointMessage='" + pointMessage + '\'' +
				", pointSuccess=" + pointSuccess +
				", amountByPoint=" + amountByPoint +
				", amountWithoutPoint=" + amountWithoutPoint +
				", isSamsungPay=" + isSamsungPay +
				", isApplePay=" + isApplePay +
				", is3ds2=" + is3ds2 +
				", isYalla=" + isYalla +
				", lbxCallBackSecureHash='" + lbxCallBackSecureHash + '\'' +
				", lbxCallBackDate='" + lbxCallBackDate + '\'' +
				", isTopupSuccess=" + isTopupSuccess +
				", invoiceVat=" + invoiceVat +
				", services=" + services +
				", invoiceAmount=" + invoiceAmount +
				", invoiceFees=" + invoiceFees +
				", totalAmount=" + totalAmount +
				", tokenCustomerId='" + tokenCustomerId + '\'' +
				", tokenCard='" + tokenCard + '\'' +
				", transactionId='" + transactionId + '\'' +
				", referenceId='" + referenceId + '\'' +
				", secureHashData='" + secureHashData + '\'' +
				", secureHash='" + secureHash + '\'' +
				", isEnableRefund=" + isEnableRefund +
				", isYallaRefundPending=" + isYallaRefundPending +
				", decimalFraction=" + decimalFraction +
				'}';
	}

	public static final class Builder {
		private Integer systemTxnId;
		private Boolean success;
		private String message;
		private Integer statusCode;
		private String actionCode;
		private String authCode;
		private String refNumber;
		private String transactionNo;
		private Integer systemReference;
		private String networkReference;
		private String txnDate;
		private String receiptNumber;
		private String receiverAccountNumber;
		private String receiverName;
		private String receiveScheme;
		private String merchantReference;
		private String mwMessage;
		private String mwActionCode;
		private Boolean challengeRequired;
		private String threeDSUrl;
		private String threeDSTxnId;
		private String acsUrl;
		private String paReq;
		private String returnURL;
		private String responseURL;
		private String gatewayType;
		private String paymentServerURL;
		private String orderNumber;
		private String directoryServerTransactionId;
		private String authenticationTransactionId;
		private String cyberSourceMerchantId;
		private String cyberSourceOrgUnitId;
		private String cyberSourceFingerPrintOrgId;
		private String cyberSourceFingerPrintReference;
		private String fingerPrintServerUrl;
		private String _3dHostCardinalJSUrl;
		private List<String> displayData;
		private String pointMessage;
		private Boolean pointSuccess;
		private Integer amountByPoint;
		private Integer amountWithoutPoint;
		private Boolean isSamsungPay;
		private Boolean isApplePay;
		private Boolean is3ds2;
		private Boolean isYalla;
		private String lbxCallBackSecureHash;
		private String lbxCallBackDate;
		private Boolean isTopupSuccess;
		private Integer invoiceVat;
		private List<String> services;
		private Integer invoiceAmount;
		private Integer invoiceFees;
		private Integer totalAmount;
		private String tokenCustomerId;
		private String tokenCard;
		private String transactionId;
		private String referenceId;
		private String secureHashData;
		private String secureHash;
		private Boolean isEnableRefund;
		private Boolean isYallaRefundPending;
		private Integer decimalFraction;

		public Builder() {
		}

		public Builder systemTxnId(Integer systemTxnId) {
			this.systemTxnId = systemTxnId;
			return this;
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

		public Builder transactionNo(String transactionNo) {
			this.transactionNo = transactionNo;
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

		public Builder txnDate(String txnDate) {
			this.txnDate = txnDate;
			return this;
		}

		public Builder receiptNumber(String receiptNumber) {
			this.receiptNumber = receiptNumber;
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

		public Builder receiveScheme(String receiveScheme) {
			this.receiveScheme = receiveScheme;
			return this;
		}

		public Builder merchantReference(String merchantReference) {
			this.merchantReference = merchantReference;
			return this;
		}

		public Builder mwMessage(String mwMessage) {
			this.mwMessage = mwMessage;
			return this;
		}

		public Builder mwActionCode(String mwActionCode) {
			this.mwActionCode = mwActionCode;
			return this;
		}

		public Builder challengeRequired(Boolean challengeRequired) {
			this.challengeRequired = challengeRequired;
			return this;
		}

		public Builder threeDSUrl(String threeDSUrl) {
			this.threeDSUrl = threeDSUrl;
			return this;
		}

		public Builder threeDSTxnId(String threeDSTxnId) {
			this.threeDSTxnId = threeDSTxnId;
			return this;
		}

		public Builder acsUrl(String acsUrl) {
			this.acsUrl = acsUrl;
			return this;
		}

		public Builder paReq(String paReq) {
			this.paReq = paReq;
			return this;
		}

		public Builder returnURL(String returnURL) {
			this.returnURL = returnURL;
			return this;
		}

		public Builder responseURL(String responseURL) {
			this.responseURL = responseURL;
			return this;
		}

		public Builder gatewayType(String gatewayType) {
			this.gatewayType = gatewayType;
			return this;
		}

		public Builder paymentServerURL(String paymentServerURL) {
			this.paymentServerURL = paymentServerURL;
			return this;
		}

		public Builder orderNumber(String orderNumber) {
			this.orderNumber = orderNumber;
			return this;
		}

		public Builder directoryServerTransactionId(String directoryServerTransactionId) {
			this.directoryServerTransactionId = directoryServerTransactionId;
			return this;
		}

		public Builder authenticationTransactionId(String authenticationTransactionId) {
			this.authenticationTransactionId = authenticationTransactionId;
			return this;
		}

		public Builder cyberSourceMerchantId(String cyberSourceMerchantId) {
			this.cyberSourceMerchantId = cyberSourceMerchantId;
			return this;
		}

		public Builder cyberSourceOrgUnitId(String cyberSourceOrgUnitId) {
			this.cyberSourceOrgUnitId = cyberSourceOrgUnitId;
			return this;
		}

		public Builder cyberSourceFingerPrintOrgId(String cyberSourceFingerPrintOrgId) {
			this.cyberSourceFingerPrintOrgId = cyberSourceFingerPrintOrgId;
			return this;
		}

		public Builder cyberSourceFingerPrintReference(String cyberSourceFingerPrintReference) {
			this.cyberSourceFingerPrintReference = cyberSourceFingerPrintReference;
			return this;
		}

		public Builder fingerPrintServerUrl(String fingerPrintServerUrl) {
			this.fingerPrintServerUrl = fingerPrintServerUrl;
			return this;
		}

		public Builder _3dHostCardinalJSUrl(String _3dHostCardinalJSUrl) {
			this._3dHostCardinalJSUrl = _3dHostCardinalJSUrl;
			return this;
		}

		public Builder displayData(List<String> displayData) {
			this.displayData = displayData;
			return this;
		}

		public Builder pointMessage(String pointMessage) {
			this.pointMessage = pointMessage;
			return this;
		}

		public Builder pointSuccess(Boolean pointSuccess) {
			this.pointSuccess = pointSuccess;
			return this;
		}

		public Builder amountByPoint(Integer amountByPoint) {
			this.amountByPoint = amountByPoint;
			return this;
		}

		public Builder amountWithoutPoint(Integer amountWithoutPoint) {
			this.amountWithoutPoint = amountWithoutPoint;
			return this;
		}

		public Builder isSamsungPay(Boolean isSamsungPay) {
			this.isSamsungPay = isSamsungPay;
			return this;
		}

		public Builder isApplePay(Boolean isApplePay) {
			this.isApplePay = isApplePay;
			return this;
		}

		public Builder is3ds2(Boolean is3ds2) {
			this.is3ds2 = is3ds2;
			return this;
		}

		public Builder isYalla(Boolean isYalla) {
			this.isYalla = isYalla;
			return this;
		}

		public Builder lbxCallBackSecureHash(String lbxCallBackSecureHash) {
			this.lbxCallBackSecureHash = lbxCallBackSecureHash;
			return this;
		}

		public Builder lbxCallBackDate(String lbxCallBackDate) {
			this.lbxCallBackDate = lbxCallBackDate;
			return this;
		}

		public Builder isTopupSuccess(Boolean isTopupSuccess) {
			this.isTopupSuccess = isTopupSuccess;
			return this;
		}

		public Builder invoiceVat(Integer invoiceVat) {
			this.invoiceVat = invoiceVat;
			return this;
		}

		public Builder services(List<String> services) {
			this.services = services;
			return this;
		}

		public Builder invoiceAmount(Integer invoiceAmount) {
			this.invoiceAmount = invoiceAmount;
			return this;
		}

		public Builder invoiceFees(Integer invoiceFees) {
			this.invoiceFees = invoiceFees;
			return this;
		}

		public Builder totalAmount(Integer totalAmount) {
			this.totalAmount = totalAmount;
			return this;
		}

		public Builder tokenCustomerId(String tokenCustomerId) {
			this.tokenCustomerId = tokenCustomerId;
			return this;
		}

		public Builder tokenCard(String tokenCard) {
			this.tokenCard = tokenCard;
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

		public Builder isEnableRefund(Boolean isEnableRefund) {
			this.isEnableRefund = isEnableRefund;
			return this;
		}

		public Builder isYallaRefundPending(Boolean isYallaRefundPending) {
			this.isYallaRefundPending = isYallaRefundPending;
			return this;
		}

		public Builder decimalFraction(Integer decimalFraction) {
			this.decimalFraction = decimalFraction;
			return this;
		}

		public PayByCardResponse build() {
			return new PayByCardResponse(this);
		}
	}
}
