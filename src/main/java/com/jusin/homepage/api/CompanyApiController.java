package com.jusin.homepage.api;

import com.jusin.homepage.domain.Certification;
import com.jusin.homepage.domain.CompanyInfo;
import com.jusin.homepage.domain.Facility;
import com.jusin.homepage.domain.HistoryItem;
import com.jusin.homepage.domain.Product;
import com.jusin.homepage.service.CatalogService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** React 화면이 사용하는 조회용 REST API */
@RestController
@RequestMapping("/api")
public class CompanyApiController {

    private final CompanyInfo company;
    private final CatalogService catalog;

    public CompanyApiController(CompanyInfo company, CatalogService catalog) {
        this.company = company;
        this.catalog = catalog;
    }

    @GetMapping("/company")
    public CompanyInfo company() {
        return company;
    }

    @GetMapping("/products")
    public List<Product> products() {
        return catalog.products();
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Product> product(@PathVariable String id) {
        return ResponseEntity.of(catalog.product(id));
    }

    @GetMapping("/facilities")
    public List<Facility> facilities() {
        return catalog.facilities();
    }

    @GetMapping("/certifications")
    public List<Certification> certifications() {
        return catalog.certifications();
    }

    @GetMapping("/history")
    public List<HistoryItem> history() {
        return catalog.history();
    }
}
