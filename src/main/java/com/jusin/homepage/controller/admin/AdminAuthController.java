package com.jusin.homepage.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * [Controller] 관리자 로그인 화면.
 * 화면(GET)만 여기서 보여 주고, 아이디·비밀번호 확인(POST /admin/login)은
 * 스프링 시큐리티가 대신 처리해요. (config.SecurityConfig 참고)
 */
@Controller
public class AdminAuthController {

    @GetMapping("/admin/login")
    public String loginForm() {
        return "admin/login";
    }
}
