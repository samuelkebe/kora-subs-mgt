package com.itcentrex.domain.models.paySky;

public class CategoryCode {
    Integer id;
    String value;

    public CategoryCode() {
    }

    private CategoryCode(Builder builder) {
        setId(builder.id);
        setValue(builder.value);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public static final class Builder {
        private Integer id;
        private String value;

        public Builder() {
        }

        public Builder id(Integer val) {
            id = val;
            return this;
        }

        public Builder value(String val) {
            value = val;
            return this;
        }

        public CategoryCode build() {
            return new CategoryCode(this);
        }
    }
}
