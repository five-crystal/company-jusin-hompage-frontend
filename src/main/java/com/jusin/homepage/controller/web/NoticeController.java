package com.jusin.homepage.controller.web;

import com.jusin.homepage.service.NoticeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * [Controller] 공지사항 — 목록(검색·페이징)과 상세.
 */
@Controller
@RequestMapping("/notice")
public class NoticeController {

    private final NoticeService noticeService;

    public NoticeController(NoticeService noticeService) {
        this.noticeService = noticeService;
    }

    /** GET /notice?page=2&keyword=휴무 */
    @GetMapping
    public String list(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(required = false) String keyword,
                       Model model) {
        model.addAttribute("menu", "notice");
        model.addAttribute("result", noticeService.findPage(page, keyword));
        model.addAttribute("keyword", keyword);
        return "notice/list";
    }

    /** GET /notice/5 : 글 보기 (조회수 +1) */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("menu", "notice");
        model.addAttribute("notice", noticeService.read(id));
        return "notice/detail";
    }
}
