package com.ssafy.backend.global.validator;

import com.ssafy.backend.global.annotation.ValidProfileImage;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

public class ProfileImageValidator implements ConstraintValidator<ValidProfileImage, MultipartFile> {

    // 1. 용량 제한: 2MB
    private static final long MAX_SIZE = 2 * 1024 * 1024;

    // 2. 허용 ContentType: jpeg, jpg, png
    private static final List<String> ALLOWED_TYPES = Arrays.asList(
            "image/jpeg", "image/png", "image/jpg"
    );

    @Override
    public boolean isValid(MultipartFile file, ConstraintValidatorContext context) {
        // null이거나 비어있으면 통과
        if (file == null || file.isEmpty()) {
            return true;
        }

        // 1. 용량 체크
        if (file.getSize() > MAX_SIZE) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("이미지 크기는 2MB를 초과할 수 없습니다.")
                    .addConstraintViolation();
            return false;
        }

        // 2. ContentType 체크
        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_TYPES.contains(contentType)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("지원하지 않는 파일 형식입니다. (jpg, png만 가능)")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }
}