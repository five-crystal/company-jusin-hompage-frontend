package com.jusin.homepage.controller.admin;

import com.jusin.homepage.dto.NoticeForm;
import com.jusin.homepage.service.NoticeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * [Controller] 관리자 공지사항 관리 — CRUD 를 JSP 로 구현한 예시.
 *
 * <pre>
 *  GET  /admin/notices             목록          (R)
 *  GET  /admin/notices/new         작성 화면
 *  POST /admin/notices             등록          (C)
 *  GET  /admin/notices/{id}/edit   수정 화면
 *  POST /admin/notices/{id}        수정          (U)
 *  POST /admin/notices/{id}/delete 삭제          (D)
 * </pre>
 * HTML 폼은 GET/POST 만 보낼 수 있어서 수정·삭제도 POST 로 받아요.
 */
@Controller
@RequestMapping("/admin/notices")
public class AdminNoticeController {

    private final NoticeService noticeService;

    public AdminNoticeController(NoticeService noticeService) {
        this.noticeService = noticeService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("adminMenu", "notices");
        model.addAttribute("result", noticeService.findPage(page, keyword));
        model.addAttribute("keyword", keyword);
        return "admin/notice-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("adminMenu", "notices");
        model.addAttribute("noticeForm", new NoticeForm());
        return "admin/notice-form";        // 작성·수정이 같은 JSP 를 써요 (noticeId 유무로 구분)
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("noticeForm") NoticeForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("adminMenu", "notices");
            return "admin/notice-form";
        }
        noticeService.create(form);
        redirectAttributes.addFlashAttribute("successMessage", "공지사항을 등록했어요.");
        return "redirect:/admin/notices";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("adminMenu", "notices");
        model.addAttribute("noticeId", id);
        model.addAttribute("noticeForm", NoticeForm.from(noticeService.findById(id)));
        return "admin/notice-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("noticeForm") NoticeForm form,
                         BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("adminMenu", "notices");
            model.addAttribute("noticeId", id);
            return "admin/notice-form";
        }
        noticeService.update(id, form);
        redirectAttributes.addFlashAttribute("successMessage", "공지사항을 수정했어요.");
        return "redirect:/admin/notices";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        noticeService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "공지사항을 삭제했어요.");
        return "redirect:/admin/notices";
    }
}
