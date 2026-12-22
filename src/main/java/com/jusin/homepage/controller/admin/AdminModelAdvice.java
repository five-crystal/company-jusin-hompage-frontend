package com.jusin.homepage.controller.admin;

import com.jusin.homepage.service.InquiryService;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * 관리자 화면 공통 Model 값.
 * 왼쪽 메뉴의 "고객문의" 옆에 안 읽은 개수(배지)를 보여 주려고 모든 관리자 화면에 넣어요.
 */
@ControllerAdvice(basePackages = "com.jusin.homepage.controller.admin")
public class AdminModelAdvice {

    private final InquiryService inquiryService;

    public AdminModelAdvice(InquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }

    @ModelAttribute("unreadCount")
    public int unreadCount() {
        return inquiryService.countUnread();
    }
}
