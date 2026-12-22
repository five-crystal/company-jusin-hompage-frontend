package com.jusin.homepage.domain;

/**
 * [Model] 연혁 = history 테이블의 한 줄.
 */
public class HistoryItem {

    /** 번호 */
    private Long id;
    /** 시기 (예: 1970년대) */
    private String period;
    /** 제목 */
    private String title;
    /** 설명 */
    private String description;
    /** 정렬 순서 */
    private int sortOrder;

    // ---- getter / setter : MyBatis 는 setter 로 값을 채우고, JSP(EL) 는 getter 로 값을 읽어요 ----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }
}
