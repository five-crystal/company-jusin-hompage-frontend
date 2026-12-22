package com.jusin.homepage.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * 사용자 화면 Controller 테스트 (MockMvc).
 * MockMvc 는 서버를 띄우지 않고 "Controller 가 어떤 View 이름과 Model 을 돌려주는지"만 확인해요.
 * (JSP 가 실제로 그려지는지는 JspRenderingTest 에서 확인)
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class WebControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void 메인은_필요한_데이터를_모두_Model_에_담는다() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("main/index"))
                .andExpect(model().attributeExists("products", "certifications", "historyList", "notices", "company", "img"));
    }

    @Test
    void 없는_제품은_404_화면() throws Exception {
        mvc.perform(get("/products/99999"))
                .andExpect(status().isNotFound())
                .andExpect(view().name("error/404"));
    }

    @Test
    void 설비_종류는_허용된_값만_받는다() throws Exception {
        mvc.perform(get("/facilities").param("type", "HACK"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("type", (Object) null));
    }

    @Test
    void 문의_입력값이_틀리면_같은_화면에_오류를_보여준다() throws Exception {
        mvc.perform(post("/contact").with(csrf())
                        .param("name", "")
                        .param("email", "not-email")
                        .param("message", "내용"))
                .andExpect(status().isOk())
                .andExpect(view().name("contact/form"))
                .andExpect(model().attributeHasFieldErrors("inquiryForm", "name", "email", "agree"));
    }

    @Test
    void 문의가_접수되면_redirect_하고_메시지를_한번_보여준다() throws Exception {
        mvc.perform(post("/contact").with(csrf())
                        .param("name", "홍길동")
                        .param("email", "test@example.com")
                        .param("message", "견적 문의")
                        .param("agree", "true"))
                .andExpect(redirectedUrl("/contact"))
                .andExpect(flash().attributeExists("successMessage"));
    }

    @Test
    void CSRF_토큰이_없으면_거절한다() throws Exception {
        mvc.perform(post("/contact").param("name", "x"))
                .andExpect(status().isForbidden());
    }
}
