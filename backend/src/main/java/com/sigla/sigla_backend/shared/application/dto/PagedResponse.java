package com.sigla.sigla_backend.shared.application.dto;

import java.util.List;

public record PagedResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages) {

    public static <T> PagedResponse<T> of(List<T> allItems, int page, int size) {
        var totalElements = allItems.size();
        var totalPages = size <= 0 ? 0 : (int) Math.ceil((double) totalElements / size);
        var fromIndex = Math.min(page * size, totalElements);
        var toIndex = Math.min(fromIndex + size, totalElements);
        return new PagedResponse<>(allItems.subList(fromIndex, toIndex), page, size, totalElements, totalPages);
    }
}
