package com.jusin.homepage.common;

import com.jusin.homepage.config.CompanyProperties;
import com.jusin.homepage.domain.ImageSlot;
import com.jusin.homepage.service.ImageSlotService;
import java.util.Map;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * 모든 "사용자 화면" Controller 에 공통으로 Model 값을 넣어 주는 곳.
 *
 * <p>@ModelAttribute 메서드는 각 Controller 메서드가 실행되기 <b>전에</b> 먼저 실행돼요.
 * 그래서 헤더·푸터처럼 모든 페이지에 필요한 값을 Controller 마다 넣지 않아도 돼요.</p>
 *
 * <ul>
 *   <li>{@code company} : 회사 정보 → JSP 에서 ${company.phone}</li>
 *   <li>{@code img}     : 사진 슬롯 Map → JSP 에서 ${img['main-hero-pc'].url}</li>
 * </ul>
 */
@ControllerAdvice(basePackages = "com.jusin.homepage.controller.web")
public class GlobalModelAdvice {

    private final CompanyProperties company;
    private final ImageSlotService imageSlotService;

    public GlobalModelAdvice(CompanyProperties company, ImageSlotService imageSlotService) {
        this.company = company;
        this.imageSlotService = imageSlotService;
    }

    @ModelAttribute("company")
    public CompanyProperties company() {
        return company;
    }

    @ModelAttribute("img")
    public Map<String, ImageSlot> images() {
        return imageSlotService.findAllAsMap();
    }
}
