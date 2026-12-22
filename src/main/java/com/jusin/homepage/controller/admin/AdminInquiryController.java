package com.jusin.homepage.controller.admin;

import com.jusin.homepage.service.InquiryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * [Controller] 관리자 고객문의 확인.
 */
@Controller
@RequestMapping("/admin/inquiries")
public class AdminInquiryController {

    private final InquiryService inquiryService;

    public AdminInquiryController(InquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("adminMenu", "inquiries");
        model.addAttribute("inquiries", inquiryService.findAll());
        return "admin/inquiry-list";
    }

    /** 상세를 열면 읽음 처리돼요. */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("adminMenu", "inquiries");
        model.addAttribute("inquiry", inquiryService.read(id));
        // 읽음 처리 직후라 배지 숫자를 다시 계산해 덮어써요 (AdminModelAdvice 는 읽기 전에 실행되기 때문)
        model.addAttribute("unreadCount", inquiryService.countUnread());
        return "admin/inquiry-detail";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        inquiryService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "문의를 삭제했어요.");
        return "redirect:/admin/inquiries";
    }
}
