package com.jusin.homepage.mapper;

import com.jusin.homepage.domain.Certification;
import com.jusin.homepage.domain.Facility;
import com.jusin.homepage.domain.HistoryItem;
import com.jusin.homepage.domain.Product;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 회사 소개용 "조회 전용" 데이터 접근 (제품·설비·인증·연혁).
 * 모두 읽기만 하고 구조가 단순해서 Mapper 하나로 묶었어요.
 * SQL: resources/mapper/CatalogMapper.xml
 */
@Mapper
public interface CatalogMapper {

    List<Product> findAllProducts();

    Product findProductById(Long id);

    /**
     * 설비 목록. type 이 null 이면 전체, "PRODUCTION"/"INSPECTION" 이면 그 종류만.
     * → XML 에서 MyBatis 의 동적 SQL(<if>)을 쓰는 예시예요.
     */
    List<Facility> findFacilities(@Param("type") String type);  // XML 의 <if test="type ..."> 에서 쓰려고 이름을 붙여요

    List<Certification> findAllCertifications();

    List<HistoryItem> findAllHistory();
}
