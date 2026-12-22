package com.jusin.homepage;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class HomepageApiTest {

    @Autowired
    MockMvc mvc;

    @Test
    void indexRendersJsp() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk()).andExpect(forwardedUrl("/WEB-INF/views/index.jsp"));
    }

    @Test
    void companyInfoComesFromConfig() throws Exception {
        mvc.perform(get("/api/company"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nameKo").value("주신기업사"));
    }

    @Test
    void listsProductsAndFacilities() throws Exception {
        mvc.perform(get("/api/products")).andExpect(jsonPath("$", hasSize(4)));
        mvc.perform(get("/api/facilities")).andExpect(jsonPath("$", hasSize(8)));
        mvc.perform(get("/api/products/knob-rosegold")).andExpect(jsonPath("$.images", hasSize(3)));
        mvc.perform(get("/api/products/none")).andExpect(status().isNotFound());
    }

    @Test
    void acceptsValidInquiry() throws Exception {
        mvc.perform(post("/api/inquiries").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"홍길동\",\"email\":\"a@b.com\",\"message\":\"견적 문의\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message", containsString("접수")));
    }

    @Test
    void rejectsInvalidInquiry() throws Exception {
        mvc.perform(post("/api/inquiries").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"email\":\"not-an-email\",\"message\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.email").exists())
                .andExpect(jsonPath("$.errors.message").exists());
    }
}
