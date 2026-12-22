package com.jusin.homepage.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/**
 * 단위 테스트: 스프링 없이 메서드 하나만 빠르게 확인해요.
 * 파일 앞부분 바이트(매직 넘버)로 사진 종류를 제대로 알아내는지 검사해요.
 */
class FileStorageServiceTest {

    @Test
    void JPG_PNG_WEBP_를_알아본다() {
        byte[] jpg = {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0};
        byte[] png = {(byte) 0x89, 'P', 'N', 'G', 0x0D, 0x0A};
        byte[] webp = "RIFF\0\0\0\0WEBP".getBytes(StandardCharsets.US_ASCII);

        assertThat(FileStorageService.detectImageExtension(jpg)).isEqualTo("jpg");
        assertThat(FileStorageService.detectImageExtension(png)).isEqualTo("png");
        assertThat(FileStorageService.detectImageExtension(webp)).isEqualTo("webp");
    }

    @Test
    void 사진이_아니면_null() {
        assertThat(FileStorageService.detectImageExtension("<script>".getBytes(StandardCharsets.US_ASCII))).isNull();
        assertThat(FileStorageService.detectImageExtension(new byte[0])).isNull();
    }
}
