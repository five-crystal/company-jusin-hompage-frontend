package com.jusin.homepage.domain;

/** 생산 설비 또는 품질 검사 장비 */
public record Facility(
        String id,
        String type,
        String name,
        String model,
        String description,
        String image) {
}
