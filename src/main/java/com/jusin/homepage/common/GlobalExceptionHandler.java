package com.jusin.homepage.common;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * JSP 화면을 돌려주는 Controller 에서 생긴 예외를 한곳에서 처리해요.
 * (REST API 의 예외는 api.ApiExceptionHandler 가 JSON 으로 처리해요)
 */
@ControllerAdvice(basePackages = {"com.jusin.homepage.controller.web", "com.jusin.homepage.controller.admin"})
public class GlobalExceptionHandler {

    /** 없는 글·제품 → 404 안내 화면 (/WEB-INF/views/error/404.jsp) */
    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String notFound(NotFoundException e, Model model) {
        model.addAttribute("message", e.getMessage());
        return "error/404";
    }
}
