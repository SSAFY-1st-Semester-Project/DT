package com.ssafy.backend.global.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    INVALID_INPUT_VALUE(400, "입력값이 올바르지 않습니다."),
    INTERNAL_SERVER_ERROR(500, "서버 내부 오류가 발생했습니다."),

    DIARY_FORBIDDEN(403, "일기에 접근할 권한이 없습니다."),

    MEMBER_NOT_FOUND(404, "회원을 찾을 수 없습니다."),
    ATTRACTION_DETAIL_NOT_FOUND(404, "여행지 상세 정보를 찾을 수 없습니다."),
    DIARY_NOT_FOUND(404, "일기를 찾을 수 없습니다."),

    IMAGE_CONVERT_FAIL(500, "이미지 변환 중 오류가 발생했습니다."),
    INVALID_FILE_TYPE(400, "지원하지 않는 파일 형식입니다."),
    FILE_UPLOAD_FAIL(500, "파일 저장 중 오류가 발생했습니다.");

    private final int status;
    private final String message;
}
