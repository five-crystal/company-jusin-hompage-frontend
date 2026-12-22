package com.jusin.homepage;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/** 실제 톰캣을 띄워서 JSP가 끝까지 그려지는지 확인 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class JspRenderingTest {

    @Autowired
    TestRestTemplate rest;

    @Test
    void indexPageRendersCompanyInfo() {
        ResponseEntity<String> res = rest.getForEntity("/", String.class);
        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(res.getBody())
                .contains("<title>주신기업사")
                .contains("id=\"root\"")
                .contains("/app/app.js")
                .contains("/js/common.js");
    }
}
