package com.itcentrex.domain.models.paySky;

public class Bank {
    Integer id;
    String code;
    String name;

    public Bank() {
    }

    private Bank(Builder builder) {
        setId(builder.id);
        setCode(builder.code);
        setName(builder.name);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public static final class Builder {
        private Integer id;
        private String code;
        private String name;

        public Builder() {
        }

        public Builder id(Integer val) {
            id = val;
            return this;
        }

        public Builder code(String val) {
            code = val;
            return this;
        }

        public Builder name(String val) {
            name = val;
            return this;
        }

        public Bank build() {
            return new Bank(this);
        }
    }
}
