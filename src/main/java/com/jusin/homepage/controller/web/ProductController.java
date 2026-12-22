package com.jusin.homepage.controller.web;

import com.jusin.homepage.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * [Controller] 제품소개 — 목록과 상세.
 */
@Controller
@RequestMapping("/products")
public class ProductController {

    private final CatalogService catalogService;

    public ProductController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    /** GET /products : 제품 목록 */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("menu", "product");
        model.addAttribute("products", catalogService.findProducts());
        return "product/list";
    }

    /**
     * GET /products/3 : 제품 상세
     * {id} 자리의 값이 @PathVariable 로 들어와요. 없는 번호면 Service 가 NotFoundException → 404 화면.
     */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("menu", "product");
        model.addAttribute("product", catalogService.findProduct(id));
        model.addAttribute("products", catalogService.findProducts());   // 아래 "다른 제품" 목록용
        return "product/detail";
    }
}
