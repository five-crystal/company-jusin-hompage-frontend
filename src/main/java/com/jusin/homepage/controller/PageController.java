package com.jusin.homepage.controller;

import com.jusin.homepage.domain.CompanyInfo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/** JSP 페이지를 돌려주는 컨트롤러 */
@Controller
public class PageController {

    private final CompanyInfo company;

    public PageController(CompanyInfo company) {
        this.company = company;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("company", company);
        return "index";
    }
}
