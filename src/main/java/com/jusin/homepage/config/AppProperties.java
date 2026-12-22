package com.jusin.homepage.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * application.yml 의 {@code app.*} 설정값을 담는 객체.
 *
 * <pre>
 * app:
 *   upload-dir: ./uploads      → uploadDir
 *   admin:
 *     username: admin          → admin.username
 *     password: admin1234      → admin.password
 * </pre>
 * 이렇게 설정을 객체로 묶어 두면 여러 곳에서 @Value 로 하나씩 읽는 것보다 관리가 쉬워요.
 */
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    /** 관리자가 올린 사진을 저장할 폴더 */
    private String uploadDir = "./uploads";

    /** 관리자 계정 */
    private final Admin admin = new Admin();

    public String getUploadDir() {
        return uploadDir;
    }

    public void setUploadDir(String uploadDir) {
        this.uploadDir = uploadDir;
    }

    public Admin getAdmin() {
        return admin;
    }

    /** 관리자 로그인 정보 */
    public static class Admin {
        private String username;
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}
