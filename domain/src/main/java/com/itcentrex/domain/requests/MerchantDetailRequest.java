package com.itcentrex.domain.requests;

public class MerchantDetailRequest {
        private String merchantId;

    public MerchantDetailRequest() {
    }

    public MerchantDetailRequest(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    private MerchantDetailRequest(Builder builder) {
        merchantId = builder.merchantId;
    }


    /**
     * {@code MerchantDetailRequest} builder static inner class.
     */
    public static final class Builder {
        private String merchantId;

        public Builder() {
        }

        /**
         * Sets the {@code merchantId} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code merchantId} to set
         * @return a reference to this Builder
         */
        public Builder merchantId(String val) {
            merchantId = val;
            return this;
        }

        /**
         * Returns a {@code MerchantDetailRequest} built from the parameters previously set.
         *
         * @return a {@code MerchantDetailRequest} built with parameters of this {@code MerchantDetailRequest.Builder}
         */
        public MerchantDetailRequest build() {
            return new MerchantDetailRequest(this);
        }
    }
}
