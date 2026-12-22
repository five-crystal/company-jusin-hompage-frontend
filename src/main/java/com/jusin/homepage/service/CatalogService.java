package com.jusin.homepage.service;

import com.jusin.homepage.common.NotFoundException;
import com.jusin.homepage.domain.Certification;
import com.jusin.homepage.domain.Facility;
import com.jusin.homepage.domain.HistoryItem;
import com.jusin.homepage.domain.Product;
import com.jusin.homepage.mapper.CatalogMapper;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 회사 소개 데이터(제품·설비·인증·연혁) 조회.
 * readOnly = true : 읽기만 하는 트랜잭션이라고 알려 주면 DB 가 조금 더 가볍게 처리해요.
 */
@Service
@Transactional(readOnly = true)
public class CatalogService {

    private final CatalogMapper catalogMapper;

    public CatalogService(CatalogMapper catalogMapper) {
        this.catalogMapper = catalogMapper;
    }

    public List<Product> findProducts() {
        return catalogMapper.findAllProducts();
    }

    public Product findProduct(Long id) {
        Product product = catalogMapper.findProductById(id);
        if (product == null) {
            throw new NotFoundException("요청하신 제품을 찾을 수 없어요.");
        }
        return product;
    }

    /** @param type null 또는 빈 값이면 전체, PRODUCTION / INSPECTION 이면 그 종류만 */
    public List<Facility> findFacilities(String type) {
        return catalogMapper.findFacilities(type);
    }

    public List<Certification> findCertifications() {
        return catalogMapper.findAllCertifications();
    }

    public List<HistoryItem> findHistory() {
        return catalogMapper.findAllHistory();
    }
}
