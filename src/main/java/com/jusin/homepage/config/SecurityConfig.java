package com.jusin.homepage.config;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

/**
 * 보안 설정 (Spring Security).
 *
 * <ul>
 *   <li>/admin/** : 관리자만 들어갈 수 있어요. 로그인하지 않았으면 /admin/login 으로 보내요.</li>
 *   <li>나머지 : 누구나 볼 수 있어요.</li>
 *   <li>CSRF 보호 : 다른 사이트가 몰래 우리 서버로 POST 요청을 보내는 공격을 막아요.
 *       그래서 모든 POST 폼과 React 의 요청에 CSRF 토큰을 함께 보내요.</li>
 * </ul>
 *
 * <p>※ requestMatchers 에 문자열 대신 antMatcher(...) 를 쓴 이유:
 * JSP 서블릿·H2 콘솔 서블릿처럼 서블릿이 여러 개 등록되어 있으면
 * 스프링 시큐리티가 "어느 서블릿 경로인지" 헷갈려하며 오류를 내기 때문이에요.</p>
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        // JSP 는 화면을 그리는 도중에 CSRF 토큰을 꺼내 쓰는데, 그때 만들면 이미 응답이 나가기 시작해서
        // 세션에 저장하지 못할 수 있어요. 그래서 요청이 들어오자마자 토큰을 미리 만들어 두도록 설정해요.
        CsrfTokenRequestAttributeHandler csrfHandler = new CsrfTokenRequestAttributeHandler();
        csrfHandler.setCsrfRequestAttributeName(null);

        http
            // ---- 어떤 주소에 누가 들어올 수 있는지 ----
            .authorizeHttpRequests(auth -> auth
                // Controller → JSP 로 넘어가는 내부 이동(forward/include)과 오류 페이지는 검사하지 않아요.
                .dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.INCLUDE, DispatcherType.ERROR).permitAll()
                .requestMatchers(antMatcher("/admin/login")).permitAll()
                .requestMatchers(antMatcher("/admin/**")).hasRole("ADMIN")
                .anyRequest().permitAll())

            // ---- 로그인 화면은 우리가 만든 JSP 를 써요 ----
            .formLogin(form -> form
                .loginPage("/admin/login")              // GET  : 로그인 화면 (AdminAuthController)
                .loginProcessingUrl("/admin/login")     // POST : 아이디·비밀번호 확인은 스프링 시큐리티가 처리
                .defaultSuccessUrl("/admin", true)      // 성공하면 관리자 첫 화면으로
                .failureUrl("/admin/login?error"))      // 실패하면 다시 로그인 화면으로

            .logout(logout -> logout
                .logoutUrl("/admin/logout")             // POST /admin/logout
                .logoutSuccessUrl("/admin/login?logout"))

            // ---- 로그인 안 한 사람이 관리자 주소에 들어오면 ----
            //  · React 가 부르는 API(/admin/api/**) : 화면 이동 대신 401 상태 코드만 돌려줘요 (React 가 처리)
            //  · 나머지 관리자 화면                 : 로그인 화면으로 보내요
            //  위에서부터 차례로 맞는 규칙을 찾기 때문에 더 좁은 주소(/admin/api/**)를 먼저 적어요.
            .exceptionHandling(ex -> ex
                .defaultAuthenticationEntryPointFor(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED),
                        antMatcher("/admin/api/**"))
                .defaultAuthenticationEntryPointFor(new LoginUrlAuthenticationEntryPoint("/admin/login"),
                        antMatcher("/admin/**")))

            .csrf(csrf -> csrf
                .csrfTokenRequestHandler(csrfHandler)
                .ignoringRequestMatchers(antMatcher("/h2-console/**")))   // 개발용 H2 콘솔은 예외

            // H2 콘솔은 화면을 <frame> 으로 그려서, 같은 사이트 안에서는 frame 을 허용해요.
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }

    /** 비밀번호를 그대로 저장하지 않고 BCrypt 로 암호화해서 비교해요. */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 관리자 계정 (메모리에 1개).
     * 아이디·비밀번호는 application.yml 의 app.admin 에서 읽어요.
     * 관리자가 여러 명 필요해지면 DB 에 회원 테이블을 만들고 UserDetailsService 를 직접 구현하면 돼요.
     */
    @Bean
    public UserDetailsService userDetailsService(AppProperties props, PasswordEncoder encoder) {
        AppProperties.Admin admin = props.getAdmin();
        if (admin.getPassword() == null || admin.getPassword().isBlank()) {
            throw new IllegalStateException("관리자 비밀번호(app.admin.password / ADMIN_PASSWORD)를 설정해 주세요.");
        }
        return new InMemoryUserDetailsManager(
                User.withUsername(admin.getUsername())
                        .password(encoder.encode(admin.getPassword()))
                        .roles("ADMIN")
                        .build());
    }
}
