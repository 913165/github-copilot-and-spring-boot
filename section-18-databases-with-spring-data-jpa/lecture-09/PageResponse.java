package com.cityshop;

import java.util.List;
import org.springframework.data.domain.Page;

public record PageResponse(
        List<Product> items, int page, int totalPages, long totalItems) {
    public static PageResponse from(Page<Product> page) {
        return new PageResponse(page.getContent(), page.getNumber(),
                page.getTotalPages(), page.getTotalElements());
    }
}
