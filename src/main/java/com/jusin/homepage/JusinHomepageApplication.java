package com.jusin.homepage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
@ConfigurationPropertiesScan
public class JusinHomepageApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(JusinHomepageApplication.class, args);
    }

    /** 외부 톰캣에 WAR로 배포할 때 사용 */
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(JusinHomepageApplication.class);
    }
}
