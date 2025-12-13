package com.ssafy.backend.global.response;

import java.util.List;
import java.util.function.Function;

public record PageResponse<T>(
        List<T> content,    // 실제 데이터
        int currentPage,    // 현재 페이지
        long totalElements, // 전체 데이터 수
        int totalPages,     // 전체 페이지 수
        int size,           // 페이지 크기
        boolean hasPrev,    // 첫 페이지
        boolean hasNext     // 마지막 페이지
) {
    // 정적 팩토리 메서드
    public static <T> PageResponse<T> of(List<T> content, int currentPage, int size, long totalElements) {
        int totalPages = (int) Math.ceil((double) totalElements / size);
        boolean hasPrev = currentPage > 1;
        boolean hasNext = currentPage < totalPages;
        return new PageResponse<>(content, currentPage, totalElements, totalPages, size, hasPrev, hasNext);
    }

    public <R> PageResponse<R> map(Function<T, R> mapper) {
        List<R> mappedContent = content.stream()
                .map(mapper)
                .toList();
        return new PageResponse<>(mappedContent, currentPage, totalElements, totalPages, size, hasPrev, hasNext);
    }
}