package com.jusin.homepage.controller.admin;

import com.jusin.homepage.service.ImageSlotService;
import com.jusin.homepage.service.InquiryService;
import com.jusin.homepage.service.NoticeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * [Controller] 관리자 첫 화면 (요약 정보).
 */
@Controller
public class AdminDashboardController {

    private final InquiryService inquiryService;
    private final NoticeService noticeService;
    private final ImageSlotService imageSlotService;

    public AdminDashboardController(InquiryService inquiryService, NoticeService noticeService,
                                    ImageSlotService imageSlotService) {
        this.inquiryService = inquiryService;
        this.noticeService = noticeService;
        this.imageSlotService = imageSlotService;
    }

    @GetMapping("/admin")
    public String dashboard(Model model) {
        var slots = imageSlotService.findAll();
        model.addAttribute("adminMenu", "dashboard");
        model.addAttribute("inquiries", inquiryService.findAll().stream().limit(5).toList());
        model.addAttribute("noticeCount", noticeService.findPage(1, null).getTotalCount());
        model.addAttribute("slotCount", slots.size());
        model.addAttribute("customizedCount", slots.stream().filter(s -> s.isCustomized()).count());
        return "admin/dashboard";
    }
}
