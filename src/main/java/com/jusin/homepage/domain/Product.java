package com.jusin.homepage.domain;

import java.util.Arrays;
import java.util.List;

/**
 * [Model] 제품 = product 테이블의 한 줄.
 * 사진은 직접 갖지 않고 imageSlotKey 로 image_slot 을 가리켜요.
 * (사진 관리를 "사진 슬롯" 한곳에서 하기 위해서예요)
 */
public class Product {

    /** 번호 */
    private Long id;
    /** 제품명 */
    private String name;
    /** 분류 */
    private String category;
    /** 카드에 붙는 짧은 표시 (예: RG) */
    private String tag;
    /** 한 줄 설명 */
    private String summary;
    /** 상세 설명 */
    private String description;
    /** 특징 (쉼표로 구분된 문자열) */
    private String features;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFeatures() {
        return features;
    }

    public void setFeatures(String features) {
        this.features = features;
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

    /** "a,b,c" 형태의 특징 문자열을 목록으로 바꿔 줘요. JSP 에서 ${product.featureList} 로 반복해요. */
    public List<String> getFeatureList() {
        if (features == null || features.isBlank()) {
            return List.of();
        }
        return Arrays.stream(features.split(",")).map(String::trim).filter(s -> !s.isEmpty()).toList();
    }
}
