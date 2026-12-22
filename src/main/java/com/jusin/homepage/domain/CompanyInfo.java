package com.jusin.homepage.domain;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 회사 기본 정보. 값은 application.yml 의 company.* 에서 바꿀 수 있어요.
 * JSP(EL)에서 읽을 수 있도록 getter/setter 형태로 만들었어요.
 */
@ConfigurationProperties(prefix = "company")
public class CompanyInfo {

    private String nameKo;
    private String nameEn;
    private String brand;
    private String slogan;
    private String description;
    private String ceo;
    private String address;
    private String phone;
    private String fax;
    private String email;
    private String businessNumber;

    public String getNameKo() {
        return nameKo;
    }

    public void setNameKo(String nameKo) {
        this.nameKo = nameKo;
    }

    public String getNameEn() {
        return nameEn;
    }

    public void setNameEn(String nameEn) {
        this.nameEn = nameEn;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getSlogan() {
        return slogan;
    }

    public void setSlogan(String slogan) {
        this.slogan = slogan;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCeo() {
        return ceo;
    }

    public void setCeo(String ceo) {
        this.ceo = ceo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBusinessNumber() {
        return businessNumber;
    }

    public void setBusinessNumber(String businessNumber) {
        this.businessNumber = businessNumber;
    }
}
