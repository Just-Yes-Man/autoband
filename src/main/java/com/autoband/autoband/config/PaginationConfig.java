package com.autoband.autoband.config;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public final class PaginationConfig {
    public static final int MAX_SIZE = 200;

    private PaginationConfig() {
    }

    public static Pageable toPageable(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("El parametro 'page' debe ser >= 0");
        }
        if (size <= 0 || size > MAX_SIZE) {
            throw new IllegalArgumentException("El parametro 'size' debe ser > 0 y <= " + MAX_SIZE);
        }
        return PageRequest.of(page, size);
    }
}
