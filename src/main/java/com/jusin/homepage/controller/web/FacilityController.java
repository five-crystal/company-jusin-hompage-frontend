package com.jusin.homepage.controller.web;

import com.jusin.homepage.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * [Controller] 설비·품질.
 * GET /facilities                 → 전체
 * GET /facilities?type=INSPECTION → 품질검사 장비만 (MyBatis 동적 SQL 로 걸러요)
 */
@Controller
@RequestMapping("/facilities")
public class FacilityController {

    private final CatalogService catalogService;

    public FacilityController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    /** @RequestParam(required = false) : 주소에 ?type= 이 없어도 괜찮다는 뜻 (그때는 null) */
    @GetMapping
    public String list(@RequestParam(required = false) String type, Model model) {
        // 허용된 값만 받아요. 그 밖의 값이 오면 전체 보기로 처리해요.
        String safeType = ("PRODUCTION".equals(type) || "INSPECTION".equals(type)) ? type : null;

        model.addAttribute("menu", "facility");
        model.addAttribute("type", safeType);
        model.addAttribute("facilities", catalogService.findFacilities(safeType));
        model.addAttribute("certifications", catalogService.findCertifications());
        return "facility/list";
    }
}
