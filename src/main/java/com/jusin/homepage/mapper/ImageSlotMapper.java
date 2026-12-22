package com.jusin.homepage.mapper;

import com.jusin.homepage.domain.ImageSlot;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 사진 슬롯(image_slot) 테이블 접근.
 * SQL: resources/mapper/ImageSlotMapper.xml
 */
@Mapper
public interface ImageSlotMapper {

    /** 모든 슬롯을 정렬 순서대로 */
    List<ImageSlot> findAll();

    /** 슬롯 하나 (없으면 null) */
    ImageSlot findByKey(String slotKey);

    /**
     * 관리자가 올린 사진 경로를 저장해요. null 을 넣으면 기본 사진으로 돌아가요.
     * 파라미터가 2개 이상이면 @Param 으로 XML 에서 쓸 이름을 붙여 줘야 해요.
     */
    int updateUploadPath(@Param("slotKey") String slotKey, @Param("uploadPath") String uploadPath);

    /** 대체 텍스트 수정 */
    int updateAltText(@Param("slotKey") String slotKey, @Param("altText") String altText);
}
