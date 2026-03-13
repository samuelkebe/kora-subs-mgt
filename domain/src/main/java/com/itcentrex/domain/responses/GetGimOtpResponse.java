package com.itcentrex.domain.responses;

import java.time.LocalDateTime;

public class GetGimOtpResponse {
    private String code;
    private LocalDateTime dateValidite;
    private LocalDateTime dateCreation;


    public GetGimOtpResponse() {
    }

    private GetGimOtpResponse(Builder builder) {
        setCode(builder.code);
        setDateValidite(builder.dateValidite);
        setDateCreation(builder.dateCreation);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDateTime getDateValidite() {
        return dateValidite;
    }

    public void setDateValidite(LocalDateTime dateValidite) {
        this.dateValidite = dateValidite;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    @Override
    public String toString() {
        return "GetOtpResponse{" +
                "code='" + code + '\'' +
                ", dateValidite=" + dateValidite +
                ", dateCreation=" + dateCreation +
                '}';
    }

    public static final class Builder {
        private String code;
        private LocalDateTime dateValidite;
        private LocalDateTime dateCreation;

        public Builder() {
        }

        public Builder code(String val) {
            code = val;
            return this;
        }

        public Builder dateValidite(LocalDateTime val) {
            dateValidite = val;
            return this;
        }

        public Builder dateCreation(LocalDateTime val) {
            dateCreation = val;
            return this;
        }

        public GetGimOtpResponse build() {
            return new GetGimOtpResponse(this);
        }
    }
}
