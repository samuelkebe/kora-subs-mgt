package com.itcentrex.domain.models.paySky;

import java.util.List;

public class Coutries {
    Integer id;
    String iso;
    String name;
    String phoneCode;

    List<Cities> cities;

    public Coutries() {
    }

    private Coutries(Builder builder) {
        setId(builder.id);
        setIso(builder.iso);
        setName(builder.name);
        setPhoneCode(builder.phoneCode);
        setCities(builder.cities);
    }

    public String getPhoneCode() {
        return phoneCode;
    }

    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIso() {
        return iso;
    }

    public void setIso(String iso) {
        this.iso = iso;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Cities> getCities() {
        return cities;
    }

    public void setCities(List<Cities> cities) {
        this.cities = cities;
    }

    public static final class Builder {
        private Integer id;
        private String iso;
        private String name;
        private String phoneCode;
        private List<Cities> cities;

        public Builder() {
        }

        public Builder id(Integer val) {
            id = val;
            return this;
        }

        public Builder iso(String val) {
            iso = val;
            return this;
        }

        public Builder name(String val) {
            name = val;
            return this;
        }

        public Builder phoneCode(String val) {
            phoneCode = val;
            return this;
        }

        public Builder cities(List<Cities> val) {
            cities = val;
            return this;
        }

        public Coutries build() {
            return new Coutries(this);
        }
    }

    @Override
    public String toString() {
        return "Coutries{" +
                "id=" + id +
                ", iso='" + iso + '\'' +
                ", name='" + name + '\'' +
                ", cities=" + cities +
                '}';
    }
}
