package com.itcentrex.domain.models.paySky;

public class MerchandDetail {

    private String merchantName;
    private String mobileNumber;
    private String bankName;
    private String categoryCodeName;
    private String acquirerMerchantId;
    private String address;
    private Boolean success;
    private String message;
    private Integer statusCode;

    public MerchandDetail() {
    }

    public MerchandDetail(String merchantName, String mobileNumber, String bankName, String categoryCodeName, String acquirerMerchantId, String address, Boolean success, String message, Integer statusCode) {
        this.merchantName = merchantName;
        this.mobileNumber = mobileNumber;
        this.bankName = bankName;
        this.categoryCodeName = categoryCodeName;
        this.acquirerMerchantId = acquirerMerchantId;
        this.address = address;
        this.success = success;
        this.message = message;
        this.statusCode = statusCode;
    }

    private MerchandDetail(Builder builder) {
        setMerchantName(builder.merchantName);
        setMobileNumber(builder.mobileNumber);
        setBankName(builder.bankName);
        setCategoryCodeName(builder.categoryCodeName);
        setAcquirerMerchantId(builder.acquirerMerchantId);
        setAddress(builder.address);
        setSuccess(builder.success);
        setMessage(builder.message);
        setStatusCode(builder.statusCode);
    }

    public String getMerchantName() {
        return merchantName;
    }

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getCategoryCodeName() {
        return categoryCodeName;
    }

    public void setCategoryCodeName(String categoryCodeName) {
        this.categoryCodeName = categoryCodeName;
    }

    public String getAcquirerMerchantId() {
        return acquirerMerchantId;
    }

    public void setAcquirerMerchantId(String acquirerMerchantId) {
        this.acquirerMerchantId = acquirerMerchantId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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
        return "MerchandDetail{" +
                "merchantName='" + merchantName + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", bankName='" + bankName + '\'' +
                ", categoryCodeName='" + categoryCodeName + '\'' +
                ", acquirerMerchantId='" + acquirerMerchantId + '\'' +
                ", address='" + address + '\'' +
                ", success=" + success +
                ", message='" + message + '\'' +
                ", statusCode=" + statusCode +
                '}';
    }

    /**
     * {@code MerchandDetail} builder static inner class.
     */
    public static final class Builder {
        private String merchantName;
        private String mobileNumber;
        private String bankName;
        private String categoryCodeName;
        private String acquirerMerchantId;
        private String address;
        private Boolean success;
        private String message;
        private Integer statusCode;

        public Builder() {
        }

        /**
         * Sets the {@code merchantName} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code merchantName} to set
         * @return a reference to this Builder
         */
        public Builder merchantName(String val) {
            merchantName = val;
            return this;
        }

        /**
         * Sets the {@code mobileNumber} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code mobileNumber} to set
         * @return a reference to this Builder
         */
        public Builder mobileNumber(String val) {
            mobileNumber = val;
            return this;
        }

        /**
         * Sets the {@code bankName} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code bankName} to set
         * @return a reference to this Builder
         */
        public Builder bankName(String val) {
            bankName = val;
            return this;
        }

        /**
         * Sets the {@code categoryCodeName} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code categoryCodeName} to set
         * @return a reference to this Builder
         */
        public Builder categoryCodeName(String val) {
            categoryCodeName = val;
            return this;
        }

        /**
         * Sets the {@code acquirerMerchantId} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code acquirerMerchantId} to set
         * @return a reference to this Builder
         */
        public Builder acquirerMerchantId(String val) {
            acquirerMerchantId = val;
            return this;
        }

        /**
         * Sets the {@code address} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code address} to set
         * @return a reference to this Builder
         */
        public Builder address(String val) {
            address = val;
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
         * Returns a {@code MerchandDetail} built from the parameters previously set.
         *
         * @return a {@code MerchandDetail} built with parameters of this {@code MerchandDetail.Builder}
         */
        public MerchandDetail build() {
            return new MerchandDetail(this);
        }
    }
}
