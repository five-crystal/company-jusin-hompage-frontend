package com.jusin.homepage.controller.web;

import com.jusin.homepage.dto.InquiryForm;
import com.jusin.homepage.service.InquiryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * [Controller] 고객문의 — 폼 보여 주기(GET)와 접수(POST).
 *
 * <pre>
 *  POST 처리 흐름 (PRG 패턴: Post → Redirect → Get)
 *   1) @Valid 로 입력 검사
 *   2) 오류가 있으면 → 같은 JSP 를 다시 보여 주며 오류 메시지 표시 (입력값은 그대로 유지)
 *   3) 문제가 없으면 → 저장 후 redirect:/contact
 *      (새로고침해도 같은 문의가 두 번 접수되지 않도록 GET 화면으로 다시 보내요)
 * </pre>
 */
@Controller
@RequestMapping("/contact")
public class ContactController {

    private final InquiryService inquiryService;

    public ContactController(InquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }

    /** GET /contact : 빈 폼 */
    @GetMapping
    public String form(Model model) {
        model.addAttribute("menu", "contact");
        model.addAttribute("inquiryForm", new InquiryForm());   // <form:form modelAttribute="inquiryForm"> 과 이름을 맞춰요
        return "contact/form";
    }

    /**
     * POST /contact : 접수
     * BindingResult 는 반드시 검사할 객체(@Valid ... form) 바로 뒤에 와야 해요.
     */
    @PostMapping
    public String submit(@Valid @ModelAttribute("inquiryForm") InquiryForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("menu", "contact");
            return "contact/form";
        }
        inquiryService.submit(form);
        // addFlashAttribute : redirect 후 "한 번만" 보이는 메시지
        redirectAttributes.addFlashAttribute("successMessage", "문의가 접수되었어요. 확인 후 빠르게 연락드릴게요.");
        return "redirect:/contact";
    }
}
