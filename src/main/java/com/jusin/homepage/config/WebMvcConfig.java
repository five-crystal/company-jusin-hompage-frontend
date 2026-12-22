package com.jusin.homepage.config;

import java.nio.file.Path;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 스프링 MVC 추가 설정.
 *
 * <p>관리자가 올린 사진은 프로젝트 밖의 폴더(app.upload-dir)에 저장돼요.
 * 프로젝트 안(static)에 저장하면 다시 빌드할 때 사라지기 때문이에요.
 * 그래서 브라우저가 /uploads/파일이름 으로 요청하면 그 폴더에서 파일을 찾아 주도록 연결해요.</p>
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    private final AppProperties appProperties;

    public WebMvcConfig(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 예) ./uploads → file:/home/user/project/uploads/  (끝에 / 가 꼭 있어야 폴더로 인식해요)
        String location = Path.of(appProperties.getUploadDir()).toAbsolutePath().normalize().toUri().toString();
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(location.endsWith("/") ? location : location + "/");
    }
}
