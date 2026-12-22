package com.jusin.homepage.domain;

import java.time.LocalDateTime;

public record Inquiry(
        long id,
        String name,
        String company,
        String email,
        String phone,
        String message,
        LocalDateTime createdAt) {
}
