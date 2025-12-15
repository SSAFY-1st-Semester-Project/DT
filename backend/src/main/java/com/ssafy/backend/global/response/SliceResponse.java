package com.ssafy.backend.global.response;

import java.util.List;
import java.util.function.Function;

public record SliceResponse<T, C extends SliceResponse.Cursor>(
        List<T> content,
        SliceMeta<C> meta
) {
    // ★ 1. Cursor 인터페이스를 내부에 정의
    public interface Cursor {
        @FunctionalInterface
        interface Generator<T, C extends Cursor> extends Function<T, C> {
            default C generate(T item) {
                return apply(item);
            }
        }
    }

    // ★ 2. Meta 정보 (Generic C는 위의 내부 인터페이스를 상속받아야 함)
    public record SliceMeta<C extends Cursor>(
            boolean hasNext,
            long totalElements,
            C cursor
    ) {
    }

    // ★ 3. 정적 팩토리 메서드
    public static <T, C extends Cursor> SliceResponse<T, C> of(
            List<T> content,
            boolean hasNext,
            long totalElements,
            Cursor.Generator<T, C> generator
    ) {
        C nextCursor = null;

        if (content != null && !content.isEmpty()) {
            T lastItem = content.get(content.size() - 1);
            nextCursor = generator.generate(lastItem);
        }

        return new SliceResponse<>(
                content,
                new SliceMeta<>(hasNext, totalElements, nextCursor)
        );
    }

    // ★ 4. map 메서드
    public <R> SliceResponse<R, C> map(Function<T, R> mapper) {
        List<R> mappedContent = content.stream().map(mapper).toList();
        return new SliceResponse<>(mappedContent, meta);
    }
}