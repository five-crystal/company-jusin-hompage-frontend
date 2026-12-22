package com.jusin.homepage.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * [Controller] 관리자 사진 관리 화면.
 *
 * <p>이 화면만 React 로 만들었어요. 그래서 여기서는 JSP "틀"만 돌려주고,
 * 그 안에서 React 앱(static/admin-app/admin-images.js)이 실행돼요.
 * React 는 필요한 데이터를 api.AdminImageApiController (JSON) 에서 받아요.</p>
 *
 * <pre>
 *  [JSP 방식]   GET /admin/notices → Controller 가 Model 에 목록을 담음 → JSP 가 HTML 완성
 *  [React 방식] GET /admin/images  → JSP 틀 + React 실행 → React 가 GET /admin/api/images 로 JSON 요청 → 화면 조립
 * </pre>
 */
@Controller
public class AdminImageController {

    @GetMapping("/admin/images")
    public String images(Model model) {
        model.addAttribute("adminMenu", "images");
        return "admin/images";
    }
}
