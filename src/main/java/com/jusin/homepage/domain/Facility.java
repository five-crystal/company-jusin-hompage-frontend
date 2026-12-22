package com.jusin.homepage.domain;

/**
 * [Model] 생산·검사 설비 = facility 테이블의 한 줄.
 */
public class Facility {

    /** 번호 */
    private Long id;
    /** PRODUCTION(생산) / INSPECTION(검사) */
    private String type;
    /** 설비 이름 */
    private String name;
    /** 모델명 */
    private String model;
    /** 설명 */
    private String description;
    /** 사진 슬롯 이름 */
    private String imageSlotKey;
    /** 정렬 순서 */
    private int sortOrder;

    // ---- getter / setter : MyBatis 는 setter 로 값을 채우고, JSP(EL) 는 getter 로 값을 읽어요 ----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageSlotKey() {
        return imageSlotKey;
    }

    public void setImageSlotKey(String imageSlotKey) {
        this.imageSlotKey = imageSlotKey;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    /** 화면에 보여 줄 한글 구분 이름 */
    public String getTypeName() {
        return "INSPECTION".equals(type) ? "품질검사" : "생산";
    }
}
