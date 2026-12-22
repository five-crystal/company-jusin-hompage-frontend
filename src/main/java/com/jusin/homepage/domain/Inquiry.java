package com.jusin.homepage.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * [Model] 고객 문의 = inquiry 테이블의 한 줄.
 */
public class Inquiry {

    /** 번호 */
    private Long id;
    /** 이름 */
    private String name;
    /** 회사명 */
    private String company;
    /** 이메일 */
    private String email;
    /** 연락처 */
    private String phone;
    /** 문의 내용 */
    private String message;
    /** 관리자가 읽었는지 (DB 컬럼: is_read) */
    private boolean read;
    /** 접수 시각 */
    private LocalDateTime createdAt;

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

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    /** 2026.12.01 14:30 */
    public String getCreatedText() {
        return createdAt == null ? "" : createdAt.format(DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm"));
    }
}
