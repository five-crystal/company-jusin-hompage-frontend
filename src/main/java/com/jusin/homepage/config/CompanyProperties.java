package com.jusin.homepage.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * application.yml 의 {@code company.*} 회사 정보.
 *
 * <p>common.GlobalModelAdvice 가 모든 사용자 화면의 Model 에 "company" 라는 이름으로 넣어 줘서,
 * JSP 어디서든 ${company.nameKo}, ${company.phone} 처럼 쓸 수 있어요.</p>
 *
 * <p>※ JSP 의 EL(${...})은 getter 로 값을 읽기 때문에 record 대신 getter 가 있는 클래스로 만들었어요.</p>
 */
@ConfigurationProperties(prefix = "company")
public class CompanyProperties {

    /** 회사 이름 (한글) */
    private String nameKo;

    /** 회사 이름 (한자, 로고 글자) */
    private String nameHanja;

    /** 회사 이름 (영문) */
    private String nameEn;

    /** 슬로건 */
    private String slogan;

    /** 한 줄 소개 */
    private String description;

    /** 대표자 */
    private String ceo;

    /** 주소 */
    private String address;

    /** 전화 */
    private String phone;

    /** 팩스 */
    private String fax;

    /** 이메일 */
    private String email;

    /** 사업자등록번호 */
    private String businessNumber;

    public String getNameKo() {
        return nameKo;
    }

    public void setNameKo(String nameKo) {
        this.nameKo = nameKo;
    }

    public String getNameHanja() {
        return nameHanja;
    }

    public void setNameHanja(String nameHanja) {
        this.nameHanja = nameHanja;
    }

    public String getNameEn() {
        return nameEn;
    }

    public void setNameEn(String nameEn) {
        this.nameEn = nameEn;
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
