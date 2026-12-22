package com.jusin.homepage.controller;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * 관리자 보안 + 사진 API 테스트.
 * @WithMockUser : "관리자로 로그인한 상태"를 흉내 내요.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class AdminSecurityTest {

    /** 진짜 JPG 처럼 보이는 바이트 (앞 3바이트가 JPG 매직 넘버) */
    static final byte[] JPG = {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0, 0, 0x10, 'J', 'F', 'I', 'F'};

    @Autowired
    MockMvc mvc;

    @Test
    void 로그인하지_않으면_관리자_화면은_로그인_페이지로() throws Exception {
        mvc.perform(get("/admin"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/admin/login"));
    }

    @Test
    void 로그인하지_않으면_API_는_401() throws Exception {
        mvc.perform(get("/admin/api/images")).andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void 관리자는_사진_목록을_JSON_으로_받는다() throws Exception {
        mvc.perform(get("/admin/api/images"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].slotKey").value("main-hero-pc"))
                .andExpect(jsonPath("$[0].url").value("/images/main/hero-pc.jpg"))
                .andExpect(jsonPath("$[0].customized").value(false));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void 사진을_올리면_업로드_경로로_바뀌고_되돌릴_수_있다() throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", "new.jpg", "image/jpeg", JPG);

        mvc.perform(multipart("/admin/api/images/main-hero-pc").file(file).with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customized").value(true))
                .andExpect(jsonPath("$.url").value(org.hamcrest.Matchers.startsWith("/uploads/")));

        mvc.perform(post("/admin/api/images/main-hero-pc/reset").with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.url").value("/images/main/hero-pc.jpg"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void 확장자만_jpg_인_가짜_파일은_400() throws Exception {
        MockMultipartFile fake = new MockMultipartFile("file", "evil.jpg", "image/jpeg", "<script>".getBytes());
        mvc.perform(multipart("/admin/api/images/main-hero-pc").file(fake).with(csrf()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void 없는_사진_자리는_404() throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", "a.jpg", "image/jpeg", JPG);
        mvc.perform(multipart("/admin/api/images/nope").file(file).with(csrf()))
                .andExpect(status().isNotFound());
    }
}
