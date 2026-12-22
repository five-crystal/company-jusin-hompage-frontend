package com.jusin.homepage.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * [Model] 공지사항 = notice 테이블의 한 줄.
 */
public class Notice {

    /** 번호 */
    private Long id;
    /** 제목 */
    private String title;
    /** 내용 */
    private String content;
    /** 상단 고정 여부 */
    private boolean pinned;
    /** 조회수 */
    private int viewCount;
    /** 작성 시각 */
    private LocalDateTime createdAt;
    /** 수정 시각 */
    private LocalDateTime updatedAt;

    // ---- getter / setter : MyBatis 는 setter 로 값을 채우고, JSP(EL) 는 getter 로 값을 읽어요 ----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isPinned() {
        return pinned;
    }

    public void setPinned(boolean pinned) {
        this.pinned = pinned;
    }

    public int getViewCount() {
        return viewCount;
    }

    public void setViewCount(int viewCount) {
        this.viewCount = viewCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    /*
     * JSP 의 JSTL <fmt:formatDate> 는 LocalDateTime 을 바로 못 다뤄요.
     * 그래서 화면에 쓸 날짜 문자열을 미리 만들어 주는 메서드를 둡니다.
     */

    /** 2026.12.01 */
    public String getCreatedDate() {
        return createdAt == null ? "" : createdAt.format(DateTimeFormatter.ofPattern("yyyy.MM.dd"));
    }

    /** 01 (메인 화면 날짜 상자의 큰 숫자) */
    public String getCreatedDay() {
        return createdAt == null ? "" : createdAt.format(DateTimeFormatter.ofPattern("dd"));
    }

    /** DEC 2026 (메인 화면 날짜 상자의 작은 글씨) */
    public String getCreatedMonthYear() {
        return createdAt == null ? "" : createdAt.format(DateTimeFormatter.ofPattern("MMM yyyy", Locale.ENGLISH)).toUpperCase();
    }
}
