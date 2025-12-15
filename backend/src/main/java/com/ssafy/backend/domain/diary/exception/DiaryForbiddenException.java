package com.ssafy.backend.domain.diary.exception;

import com.ssafy.backend.global.exception.BusinessException;
import com.ssafy.backend.global.exception.ErrorCode;

// 예외 클래스
public class DiaryForbiddenException extends BusinessException {
    public DiaryForbiddenException() {
        super(ErrorCode.DIARY_FORBIDDEN);
    }
}