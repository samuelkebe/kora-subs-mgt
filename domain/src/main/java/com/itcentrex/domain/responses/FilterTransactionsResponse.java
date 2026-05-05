package com.itcentrex.domain.responses;

import java.util.List;

public class FilterTransactionsResponse {
    private Integer totalCountAllTransaction;
    private List<Object> transactions; // liste des transactions
    private String actionCode;
    private String authCode;
    private String refNumber;
    private String receiptNumber;
    private String systemReference;
    private String networkReference;
    private String merchantReference;
    private String transactionId;
    private String referenceId;
    private String secureHashData;
    private String secureHash;
    private Boolean success;
    private String message;
    private Integer statusCode;

    public FilterTransactionsResponse() {
    }

    public FilterTransactionsResponse(Integer totalCountAllTransaction, List<Object> transactions, String actionCode, String authCode, String refNumber, String receiptNumber, String systemReference, String networkReference, String merchantReference, String transactionId, String referenceId, String secureHashData, String secureHash, Boolean success, String message, Integer statusCode) {
        this.totalCountAllTransaction = totalCountAllTransaction;
        this.transactions = transactions;
        this.actionCode = actionCode;
        this.authCode = authCode;
        this.refNumber = refNumber;
        this.receiptNumber = receiptNumber;
        this.systemReference = systemReference;
        this.networkReference = networkReference;
        this.merchantReference = merchantReference;
        this.transactionId = transactionId;
        this.referenceId = referenceId;
        this.secureHashData = secureHashData;
        this.secureHash = secureHash;
        this.success = success;
        this.message = message;
        this.statusCode = statusCode;
    }

    private FilterTransactionsResponse(Builder builder) {
        setTotalCountAllTransaction(builder.totalCountAllTransaction);
        setTransactions(builder.transactions);
        setActionCode(builder.actionCode);
        setAuthCode(builder.authCode);
        setRefNumber(builder.refNumber);
        setReceiptNumber(builder.receiptNumber);
        setSystemReference(builder.systemReference);
        setNetworkReference(builder.networkReference);
        setMerchantReference(builder.merchantReference);
        setTransactionId(builder.transactionId);
        setReferenceId(builder.referenceId);
        setSecureHashData(builder.secureHashData);
        setSecureHash(builder.secureHash);
        setSuccess(builder.success);
        setMessage(builder.message);
        setStatusCode(builder.statusCode);
    }

    public Integer getTotalCountAllTransaction() {
        return totalCountAllTransaction;
    }

    public void setTotalCountAllTransaction(Integer totalCountAllTransaction) {
        this.totalCountAllTransaction = totalCountAllTransaction;
    }

    public List<Object> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Object> transactions) {
        this.transactions = transactions;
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

    public String getReceiptNumber() {
        return receiptNumber;
    }

    public void setReceiptNumber(String receiptNumber) {
        this.receiptNumber = receiptNumber;
    }

    public String getSystemReference() {
        return systemReference;
    }

    public void setSystemReference(String systemReference) {
        this.systemReference = systemReference;
    }

    public String getNetworkReference() {
        return networkReference;
    }

    public void setNetworkReference(String networkReference) {
        this.networkReference = networkReference;
    }

    public String getMerchantReference() {
        return merchantReference;
    }

    public void setMerchantReference(String merchantReference) {
        this.merchantReference = merchantReference;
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

    @Override
    public String toString() {
        return "FilterTransactionsResponse{" +
                "totalCountAllTransaction=" + totalCountAllTransaction +
                ", transactions=" + transactions +
                ", actionCode='" + actionCode + '\'' +
                ", authCode='" + authCode + '\'' +
                ", refNumber='" + refNumber + '\'' +
                ", receiptNumber='" + receiptNumber + '\'' +
                ", systemReference='" + systemReference + '\'' +
                ", networkReference='" + networkReference + '\'' +
                ", merchantReference='" + merchantReference + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", referenceId='" + referenceId + '\'' +
                ", secureHashData='" + secureHashData + '\'' +
                ", secureHash='" + secureHash + '\'' +
                ", success=" + success +
                ", message='" + message + '\'' +
                ", statusCode=" + statusCode +
                '}';
    }

    /**
     * {@code FilterTransactionsResponse} builder static inner class.
     */
    public static final class Builder {
        private Integer totalCountAllTransaction;
        private List<Object> transactions;
        private String actionCode;
        private String authCode;
        private String refNumber;
        private String receiptNumber;
        private String systemReference;
        private String networkReference;
        private String merchantReference;
        private String transactionId;
        private String referenceId;
        private String secureHashData;
        private String secureHash;
        private Boolean success;
        private String message;
        private Integer statusCode;

        public Builder() {
        }

        /**
         * Sets the {@code totalCountAllTransaction} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code totalCountAllTransaction} to set
         * @return a reference to this Builder
         */
        public Builder totalCountAllTransaction(Integer val) {
            totalCountAllTransaction = val;
            return this;
        }

        /**
         * Sets the {@code transactions} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code transactions} to set
         * @return a reference to this Builder
         */
        public Builder transactions(List<Object> val) {
            transactions = val;
            return this;
        }

        /**
         * Sets the {@code actionCode} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code actionCode} to set
         * @return a reference to this Builder
         */
        public Builder actionCode(String val) {
            actionCode = val;
            return this;
        }

        /**
         * Sets the {@code authCode} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code authCode} to set
         * @return a reference to this Builder
         */
        public Builder authCode(String val) {
            authCode = val;
            return this;
        }

        /**
         * Sets the {@code refNumber} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code refNumber} to set
         * @return a reference to this Builder
         */
        public Builder refNumber(String val) {
            refNumber = val;
            return this;
        }

        /**
         * Sets the {@code receiptNumber} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code receiptNumber} to set
         * @return a reference to this Builder
         */
        public Builder receiptNumber(String val) {
            receiptNumber = val;
            return this;
        }

        /**
         * Sets the {@code systemReference} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code systemReference} to set
         * @return a reference to this Builder
         */
        public Builder systemReference(String val) {
            systemReference = val;
            return this;
        }

        /**
         * Sets the {@code networkReference} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code networkReference} to set
         * @return a reference to this Builder
         */
        public Builder networkReference(String val) {
            networkReference = val;
            return this;
        }

        /**
         * Sets the {@code merchantReference} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code merchantReference} to set
         * @return a reference to this Builder
         */
        public Builder merchantReference(String val) {
            merchantReference = val;
            return this;
        }

        /**
         * Sets the {@code transactionId} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code transactionId} to set
         * @return a reference to this Builder
         */
        public Builder transactionId(String val) {
            transactionId = val;
            return this;
        }

        /**
         * Sets the {@code referenceId} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code referenceId} to set
         * @return a reference to this Builder
         */
        public Builder referenceId(String val) {
            referenceId = val;
            return this;
        }

        /**
         * Sets the {@code secureHashData} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code secureHashData} to set
         * @return a reference to this Builder
         */
        public Builder secureHashData(String val) {
            secureHashData = val;
            return this;
        }

        /**
         * Sets the {@code secureHash} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code secureHash} to set
         * @return a reference to this Builder
         */
        public Builder secureHash(String val) {
            secureHash = val;
            return this;
        }

        /**
         * Sets the {@code success} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code success} to set
         * @return a reference to this Builder
         */
        public Builder success(Boolean val) {
            success = val;
            return this;
        }

        /**
         * Sets the {@code message} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code message} to set
         * @return a reference to this Builder
         */
        public Builder message(String val) {
            message = val;
            return this;
        }

        /**
         * Sets the {@code statusCode} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code statusCode} to set
         * @return a reference to this Builder
         */
        public Builder statusCode(Integer val) {
            statusCode = val;
            return this;
        }

        /**
         * Returns a {@code FilterTransactionsResponse} built from the parameters previously set.
         *
         * @return a {@code FilterTransactionsResponse} built with parameters of this {@code FilterTransactionsResponse.Builder}
         */
        public FilterTransactionsResponse build() {
            return new FilterTransactionsResponse(this);
        }
    }
}
