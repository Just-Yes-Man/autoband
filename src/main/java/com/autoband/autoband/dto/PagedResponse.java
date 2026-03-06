package com.autoband.autoband.dto;

import java.util.List;

public record PagedResponse<T>(List<T> items, PageMeta meta) {
    public record PageMeta(int page, int size, long totalElements, int totalPages) {
    }
}
