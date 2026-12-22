package com.jusin.homepage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * React 관리자 화면이 보내는 "대체 텍스트 수정" 요청 본문(JSON).
 * <pre>{ "altText": "어두운 바닥 위의 실버 노브" }</pre>
 * record : 값만 담는 불변 객체를 짧게 만드는 자바 문법이에요. (JSON 변환에는 잘 동작해요)
 */
public record AltTextRequest(
        @NotBlank(message = "대체 텍스트를 입력해 주세요.")
        @Size(max = 255, message = "대체 텍스트는 255자 이내로 입력해 주세요.")
        String altText) {
}
