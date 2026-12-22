package com.jusin.homepage.domain;

import java.util.List;

public record Product(
        String id,
        String name,
        String category,
        String description,
        List<String> features,
        List<String> images) {
}
