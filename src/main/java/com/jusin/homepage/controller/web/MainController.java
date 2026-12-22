package com.jusin.homepage.controller.web;

import com.jusin.homepage.service.CatalogService;
import com.jusin.homepage.service.NoticeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * [Controller] 메인 페이지.
 *
 * <pre>
 *  GET /
 *   ① 필요한 데이터를 Service 에 요청하고
 *   ② Model 에 이름을 붙여 담은 뒤        (model.addAttribute("이름", 값))
 *   ③ 보여 줄 JSP 이름을 돌려줘요.          ("main/index" → /WEB-INF/views/main/index.jsp)
 *  JSP 에서는 ${이름} 으로 꺼내 써요.
 *  (company, img 는 GlobalModelAdvice 가 자동으로 넣어 줘요)
 * </pre>
 */
@Controller
public class MainController {

    private final CatalogService catalogService;
    private final NoticeService noticeService;

    public MainController(CatalogService catalogService, NoticeService noticeService) {
        this.catalogService = catalogService;
        this.noticeService = noticeService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("menu", "main");                               // 헤더에서 현재 메뉴 표시용
        model.addAttribute("products", catalogService.findProducts());
        model.addAttribute("certifications", catalogService.findCertifications());
        model.addAttribute("historyList", catalogService.findHistory());
        model.addAttribute("notices", noticeService.findLatest(4));
        return "main/index";
    }
}
