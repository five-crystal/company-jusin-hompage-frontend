package com.jusin.homepage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * 애플리케이션 시작점.
 *
 * <pre>
 *  패키지 구조 (MVC)
 *  ├─ controller.web    : [C] 일반 사용자 화면 요청 → Model 에 데이터를 담고 JSP 이름을 돌려줌
 *  ├─ controller.admin  : [C] 관리자 화면 요청 (로그인 필요)
 *  ├─ api               : [C] JSON 을 돌려주는 REST API (관리자 React 화면용)
 *  ├─ service           : 업무 로직 (트랜잭션, 파일 저장 규칙, 검증 등)
 *  ├─ mapper            : DB 접근 (MyBatis, SQL 은 resources/mapper/*.xml)
 *  ├─ domain            : [M] DB 테이블 한 줄을 담는 객체
 *  ├─ dto               : 화면 ↔ 서버 사이에서 주고받는 입력 폼·페이지 정보
 *  ├─ config            : 보안, 정적 파일, 설정값
 *  └─ common            : 모든 Controller 에 공통으로 적용되는 처리 (공통 Model, 예외)
 *  [V] View(JSP) 는 src/main/webapp/WEB-INF/views 에 있어요.
 * </pre>
 */
@SpringBootApplication
@ConfigurationPropertiesScan   // @ConfigurationProperties 클래스(설정값 묶음)를 자동으로 찾아 등록
public class JusinHomepageApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(JusinHomepageApplication.class, args);
    }

    /** 외부 톰캣에 WAR 파일로 배포할 때 톰캣이 이 메서드로 앱을 시작해요. */
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(JusinHomepageApplication.class);
    }
}
