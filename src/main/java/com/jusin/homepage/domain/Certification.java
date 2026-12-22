package com.jusin.homepage.domain;

/**
 * [Model] 인증·등록 = certification 테이블의 한 줄.
 */
public class Certification {

    /** 번호 */
    private Long id;
    /** 인증 이름 */
    private String name;
    /** 발급 기관 */
    private String issuer;
    /** 받은 해 */
    private String issuedYear;
    /** 아이콘 이름 (JSP 에서 그릴 그림을 고를 때 사용) */
    private String icon;
    /** 정렬 순서 */
    private int sortOrder;

    // ---- getter / setter : MyBatis 는 setter 로 값을 채우고, JSP(EL) 는 getter 로 값을 읽어요 ----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public String getIssuedYear() {
        return issuedYear;
    }

    public void setIssuedYear(String issuedYear) {
        this.issuedYear = issuedYear;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }
}
