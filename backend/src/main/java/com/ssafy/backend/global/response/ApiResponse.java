package com.ssafy.backend.global.response;

import com.ssafy.backend.global.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ApiResponse<T> {
    private final boolean success;
    private final T data;
    private final String message;

    public static <T> ApiResponse<T> onSuccess(T data) {
        return new ApiResponse<>(true, data, null);
    }

    public static <T> ApiResponse<T> onFailure(String message) {
        return new ApiResponse<>(false, null, message);
    }

    // [4] 실패 시 응답 (ErrorCode 사용 - 추천)
    public static <T> ApiResponse<T> onFailure(ErrorCode errorCode) {
        return new ApiResponse<>(false, null, errorCode.getMessage());
    }
}
