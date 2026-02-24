package com.itcentrex.domain.models.paySky;

public class Cities {
    Integer id;
    String name;

    public Cities() {
    }

    private Cities(Builder builder) {
        setId(builder.id);
        setName(builder.name);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public static final class Builder {
        private Integer id;
        private String name;

        public Builder() {
        }

        public Builder id(Integer val) {
            id = val;
            return this;
        }

        public Builder name(String val) {
            name = val;
            return this;
        }

        public Cities build() {
            return new Cities(this);
        }
    }
}
