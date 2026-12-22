package com.jusin.homepage.controller.web;

import com.jusin.homepage.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * [Controller] 회사소개 (인사말·개요·연혁·오시는 길).
 * 클래스에 @RequestMapping("/company") 를 붙이면 안의 모든 주소 앞에 /company 가 붙어요.
 */
@Controller
@RequestMapping("/company")
public class CompanyController {

    private final CatalogService catalogService;

    public CompanyController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    /** GET /company */
    @GetMapping
    public String about(Model model) {
        model.addAttribute("menu", "company");
        model.addAttribute("historyList", catalogService.findHistory());
        model.addAttribute("certifications", catalogService.findCertifications());
        return "company/about";
    }
}
