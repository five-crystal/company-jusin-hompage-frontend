package com.jusin.homepage.domain;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record InquiryRequest(
        @NotBlank(message = "이름을 입력해 주세요.") @Size(max = 50) String name,
        @Size(max = 100) String company,
        @NotBlank(message = "이메일을 입력해 주세요.") @Email(message = "이메일 형식이 올바르지 않아요.") String email,
        @Size(max = 30) String phone,
        @NotBlank(message = "문의 내용을 입력해 주세요.") @Size(max = 2000, message = "문의 내용은 2000자 이내로 입력해 주세요.") String message) {
}
