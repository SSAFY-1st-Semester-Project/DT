package com.ssafy.backend.domain.diary.exception;

import com.ssafy.backend.global.exception.BusinessException;
import com.ssafy.backend.global.exception.ErrorCode;

public class NotFoundDiaryException extends BusinessException {
    public NotFoundDiaryException() {
        super(ErrorCode.DIARY_NOT_FOUND);
    }
}