package com.itcentrex.domain.requests;

public class FilterTransactionsRequest {
    private String merchantId;
    private String merchantReference;
    private String terminalId;
    private String displayLength;
    private String displayStart;
    private String dateFrom;
    private String dateTo;

    public FilterTransactionsRequest() {
    }

    public FilterTransactionsRequest(String merchantId, String merchantReference, String terminalId, String displayLength, String displayStart, String dateFrom, String dateTo) {
        this.merchantId = merchantId;
        this.merchantReference = merchantReference;
        this.terminalId = terminalId;
        this.displayLength = displayLength;
        this.displayStart = displayStart;
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
    }

    private FilterTransactionsRequest(Builder builder) {
        setMerchantId(builder.merchantId);
        setMerchantReference(builder.merchantReference);
        setTerminalId(builder.terminalId);
        setDisplayLength(builder.displayLength);
        setDisplayStart(builder.displayStart);
        setDateFrom(builder.dateFrom);
        setDateTo(builder.dateTo);
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getMerchantReference() {
        return merchantReference;
    }

    public void setMerchantReference(String merchantReference) {
        this.merchantReference = merchantReference;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getDisplayLength() {
        return displayLength;
    }

    public void setDisplayLength(String displayLength) {
        this.displayLength = displayLength;
    }

    public String getDisplayStart() {
        return displayStart;
    }

    public void setDisplayStart(String displayStart) {
        this.displayStart = displayStart;
    }

    public String getDateFrom() {
        return dateFrom;
    }

    public void setDateFrom(String dateFrom) {
        this.dateFrom = dateFrom;
    }

    public String getDateTo() {
        return dateTo;
    }

    public void setDateTo(String dateTo) {
        this.dateTo = dateTo;
    }

    @Override
    public String toString() {
        return "FilterTransactionsRequest{" +
                "merchantId='" + merchantId + '\'' +
                ", merchantReference='" + merchantReference + '\'' +
                ", terminalId='" + terminalId + '\'' +
                ", displayLength='" + displayLength + '\'' +
                ", displayStart='" + displayStart + '\'' +
                ", dateFrom='" + dateFrom + '\'' +
                ", dateTo='" + dateTo + '\'' +
                '}';
    }

    /**
     * {@code FilterTransactionsRequest} builder static inner class.
     */
    public static final class Builder {
        private String merchantId;
        private String merchantReference;
        private String terminalId;
        private String displayLength;
        private String displayStart;
        private String dateFrom;
        private String dateTo;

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
         * Sets the {@code terminalId} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code terminalId} to set
         * @return a reference to this Builder
         */
        public Builder terminalId(String val) {
            terminalId = val;
            return this;
        }

        /**
         * Sets the {@code displayLength} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code displayLength} to set
         * @return a reference to this Builder
         */
        public Builder displayLength(String val) {
            displayLength = val;
            return this;
        }

        /**
         * Sets the {@code displayStart} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code displayStart} to set
         * @return a reference to this Builder
         */
        public Builder displayStart(String val) {
            displayStart = val;
            return this;
        }

        /**
         * Sets the {@code dateFrom} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code dateFrom} to set
         * @return a reference to this Builder
         */
        public Builder dateFrom(String val) {
            dateFrom = val;
            return this;
        }

        /**
         * Sets the {@code dateTo} and returns a reference to this Builder enabling method chaining.
         *
         * @param val the {@code dateTo} to set
         * @return a reference to this Builder
         */
        public Builder dateTo(String val) {
            dateTo = val;
            return this;
        }

        /**
         * Returns a {@code FilterTransactionsRequest} built from the parameters previously set.
         *
         * @return a {@code FilterTransactionsRequest} built with parameters of this {@code FilterTransactionsRequest.Builder}
         */
        public FilterTransactionsRequest build() {
            return new FilterTransactionsRequest(this);
        }
    }
}
