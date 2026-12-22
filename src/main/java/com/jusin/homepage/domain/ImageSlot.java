package com.jusin.homepage.domain;

import java.time.LocalDateTime;

/**
 * [Model] 사진 슬롯 = image_slot 테이블의 한 줄.
 *
 * 홈페이지에서 사진이 들어가는 "자리"마다 슬롯이 하나씩 있어요.
 * 관리자가 사진을 올리면 uploadPath 가 채워지고, 없으면 defaultPath(기본 사진)를 써요.
 * JSP 에서는 ${img['main-hero-pc'].url} 처럼 getUrl() 을 불러 씁니다.
 */
public class ImageSlot {

    /** 슬롯 이름 (예: main-hero-pc) */
    private String slotKey;
    /** 페이지 구분 (MAIN, BANNER, COMPANY, PRODUCT, FACILITY) */
    private String pageCode;
    /** 관리자 화면에 보이는 이름 */
    private String label;
    /** 어디에 쓰이는 사진인지 설명 */
    private String description;
    /** 권장 크기 */
    private String recommendedSize;
    /** 기본 사진 경로 */
    private String defaultPath;
    /** 관리자가 올린 사진 경로 (없으면 null) */
    private String uploadPath;
    /** 대체 텍스트 */
    private String altText;
    /** 정렬 순서 */
    private int sortOrder;
    /** 마지막 수정 시각 */
    private LocalDateTime updatedAt;

    // ---- getter / setter : MyBatis 는 setter 로 값을 채우고, JSP(EL) 는 getter 로 값을 읽어요 ----

    public String getSlotKey() {
        return slotKey;
    }

    public void setSlotKey(String slotKey) {
        this.slotKey = slotKey;
    }

    public String getPageCode() {
        return pageCode;
    }

    public void setPageCode(String pageCode) {
        this.pageCode = pageCode;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRecommendedSize() {
        return recommendedSize;
    }

    public void setRecommendedSize(String recommendedSize) {
        this.recommendedSize = recommendedSize;
    }

    public String getDefaultPath() {
        return defaultPath;
    }

    public void setDefaultPath(String defaultPath) {
        this.defaultPath = defaultPath;
    }

    public String getUploadPath() {
        return uploadPath;
    }

    public void setUploadPath(String uploadPath) {
        this.uploadPath = uploadPath;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    /** 실제로 화면에 보여 줄 사진 주소: 올린 사진이 있으면 그것, 없으면 기본 사진 */
    public String getUrl() {
        return (uploadPath != null && !uploadPath.isBlank()) ? uploadPath : defaultPath;
    }

    /** 관리자가 사진을 바꿨는지 여부 */
    public boolean isCustomized() {
        return uploadPath != null && !uploadPath.isBlank();
    }
}
