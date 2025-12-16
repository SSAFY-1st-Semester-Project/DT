package com.ssafy.backend.global.util.file;

import com.ssafy.backend.global.exception.BusinessException;
import com.ssafy.backend.global.exception.ErrorCode;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.UUID;

public class ImageUtils {

    // 프로필용 상수
    public static final String PROFILE_EXT = "jpg";
    private static final String PROFILE_FORMAT = "jpg";

    public static byte[] convertToJpg(MultipartFile file) {
        try {
            BufferedImage originalImage = ImageIO.read(file.getInputStream());

            if (originalImage == null) {
                throw new BusinessException(ErrorCode.INVALID_FILE_TYPE);
            }

            BufferedImage newImage = new BufferedImage(
                    originalImage.getWidth(), originalImage.getHeight(), BufferedImage.TYPE_INT_RGB);
            newImage.createGraphics().drawImage(originalImage, 0, 0, java.awt.Color.WHITE, null);

            try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                ImageIO.write(newImage, PROFILE_EXT, baos);
                return baos.toByteArray();
            }
        } catch (IOException e) {
            throw new BusinessException(ErrorCode.IMAGE_CONVERT_FAIL);
        }
    }

    private static String generateBasePath(String baseUrl, ImageTarget target, String filename) {
        return baseUrl + "/" + target.getDirectory() + "/" + filename;
    }

    public static String generateImageUrl(String baseUrl, ImageTarget target, String filename) {
        return generateBasePath(baseUrl, target, filename);
    }

    public static String generateProfileImageUrl(String baseUrl, Long memberId, long timestamp) {
        String filename = memberId + "." + PROFILE_EXT;
        return generateBasePath(baseUrl, ImageTarget.PROFILE, filename) + "?v=" + timestamp;
    }

    // 확장자 추출 (예: "image.png" -> "png")
    public static String extractExtension(String originalFilename) {
        int pos = originalFilename.lastIndexOf(".");
        if (pos == -1) {
            return "jpg"; // 확장자 없으면 기본값
        }
        return originalFilename.substring(pos + 1);
    }

    // 중복 방지 파일명 생성 (UUID 사용)
    public static String generateUniqueFilename(String originalFilename) {
        String extension = extractExtension(originalFilename);
        String uuid = UUID.randomUUID().toString();
        return uuid + "_" + originalFilename.replaceAll("\\s", ""); // 공백 제거
    }

}