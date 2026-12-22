package com.jusin.homepage.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * 고객문의 입력 폼 (화면 → 서버).
 *
 * <p>domain.Inquiry 와 따로 만든 이유:
 * 화면에서 받는 값(개인정보 동의 체크 등)과 DB 에 저장하는 값이 다르고,
 * 입력 검증 규칙(@NotBlank …)은 "화면 입력"에 대한 규칙이기 때문이에요.</p>
 *
 * <p>ContactController 에서 {@code @Valid} 를 붙이면 아래 규칙으로 자동 검사하고,
 * 결과는 BindingResult 에 담겨 JSP 의 {@code <form:errors>} 로 보여 줘요.</p>
 */
public class InquiryForm {

    @NotBlank(message = "이름을 입력해 주세요.")
    @Size(max = 50, message = "이름은 50자 이내로 입력해 주세요.")
    private String name;

    @Size(max = 100, message = "회사명은 100자 이내로 입력해 주세요.")
    private String company;

    @NotBlank(message = "이메일을 입력해 주세요.")
    @Email(message = "이메일 형식이 올바르지 않아요.")
    @Size(max = 100)
    private String email;

    // 비어 있어도 되지만, 입력했다면 숫자·하이픈만
    @Pattern(regexp = "^$|^[0-9\\-+ ]{8,20}$", message = "연락처는 숫자와 하이픈(-)으로 입력해 주세요.")
    private String phone;

    @NotBlank(message = "문의 내용을 입력해 주세요.")
    @Size(max = 2000, message = "문의 내용은 2000자 이내로 입력해 주세요.")
    private String message;

    @AssertTrue(message = "개인정보 수집·이용에 동의해 주세요.")
    private boolean agree;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isAgree() {
        return agree;
    }

    public void setAgree(boolean agree) {
        this.agree = agree;
    }
}
