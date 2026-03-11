package com.itcentrex.domain.requests;

public class PayByQrRequest {
	private Integer amount;
	private Integer amountTrxn;
	private String currency;
	private String merchantId;
	private String terminalId;
	private String dateTimeLocalTrxn;



	public PayByQrRequest() {
	}

	private PayByQrRequest(Builder builder) {
		setAmount(builder.amount);
		setAmountTrxn(builder.amountTrxn);
		setCurrency(builder.currency);
		setMerchantId(builder.merchantId);
		setTerminalId(builder.terminalId);
		setDateTimeLocalTrxn(builder.dateTimeLocalTrxn);
	}

	public Integer getAmount() {
		return amount;
	}

	public void setAmount(Integer amount) {
		this.amount = amount;
	}

	public Integer getAmountTrxn() {
		return amountTrxn;
	}

	public void setAmountTrxn(Integer amountTrxn) {
		this.amountTrxn = amountTrxn;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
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

	public String getDateTimeLocalTrxn() {
		return dateTimeLocalTrxn;
	}

	public void setDateTimeLocalTrxn(String dateTimeLocalTrxn) {
		this.dateTimeLocalTrxn = dateTimeLocalTrxn;
	}

	public static final class Builder {
		private Integer amount;
		private Integer amountTrxn;
		private String currency;
		private String merchantId;
		private String terminalId;
		private String dateTimeLocalTrxn;

		public Builder() {
		}

		public Builder amount(Integer val) {
			amount = val;
			return this;
		}

		public Builder amountTrxn(Integer val) {
			amountTrxn = val;
			return this;
		}

		public Builder currency(String val) {
			currency = val;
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

		public Builder dateTimeLocalTrxn(String val) {
			dateTimeLocalTrxn = val;
			return this;
		}

		public PayByQrRequest build() {
			return new PayByQrRequest(this);
		}
	}
}

