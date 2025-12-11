package com.ssafy.backend.domain.attraction.exception;

import com.ssafy.backend.global.exception.BusinessException;
import com.ssafy.backend.global.exception.ErrorCode;

public class NotFoundAttractionDetailException extends BusinessException {
    public NotFoundAttractionDetailException() {
        super(ErrorCode.ATTRACTION_DETAIL_NOT_FOUND);
    }
}