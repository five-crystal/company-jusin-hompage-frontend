package com.jusin.homepage;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

/**
 * 실제 서버(내장 톰캣)를 띄워서 JSP 가 끝까지 그려지는지 확인해요.
 * MockMvc 는 JSP 를 실행하지 않기 때문에, EL 오류(예: 없는 속성 이름) 같은 문제는 이 테스트로만 잡혀요.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class JspRenderingTest {

    @Autowired
    TestRestTemplate rest;

    @ParameterizedTest
    @ValueSource(strings = {"/", "/company", "/products", "/products/1", "/facilities", "/notice", "/notice/1", "/contact", "/admin/login"})
    void 모든_화면이_오류_없이_그려진다(String path) {
        ResponseEntity<String> res = rest.getForEntity(path, String.class);
        assertThat(res.getStatusCode().is2xxSuccessful()).as(path).isTrue();
        assertThat(res.getBody()).as(path).contains("주신기업사").contains("</html>");
    }

    @org.junit.jupiter.api.Test
    void 메인에는_참고_디자인의_주요_영역이_있다() {
        String html = rest.getForObject("/", String.class);
        assertThat(html).contains("Business Area", "OUR STRENGTH", "HISTORY", "NOTICE", "CERTIFICATION", "PRODUCTS");
    }
}
