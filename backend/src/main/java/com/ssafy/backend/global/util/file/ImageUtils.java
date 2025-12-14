package com.ssafy.backend.global.util.file;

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

            BufferedImage newImage = new BufferedImage(
                    originalImage.getWidth(), originalImage.getHeight(), BufferedImage.TYPE_INT_RGB);
            newImage.createGraphics().drawImage(originalImage, 0, 0, java.awt.Color.WHITE, null);

            try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                ImageIO.write(newImage, PROFILE_EXT, baos);
                return baos.toByteArray();
            }
        } catch (IOException e) {
            throw new RuntimeException("이미지 변환 실패", e);
        }
    }

    public static String generateUrl(String baseUrl, ImageTarget target, String filename, long timestamp) {
        return baseUrl + "/" + target.getDirectory() + "/" + filename + "?v=" + timestamp;
    }

    public static String generateProfileUrl(String baseUrl, Long memberId, long timestamp) {
        String filename = memberId + "." + PROFILE_EXT;
        return generateUrl(baseUrl, ImageTarget.PROFILE, filename, timestamp);
    }

    // ★ 3. [일반 콘텐츠용] 확장자 추출 (예: "image.png" -> "png")
    public static String extractExtension(String originalFilename) {
        int pos = originalFilename.lastIndexOf(".");
        if (pos == -1) {
            return "jpg"; // 확장자 없으면 기본값
        }
        return originalFilename.substring(pos + 1);
    }

    // ★ 4. [일반 콘텐츠용] 중복 방지 파일명 생성 (UUID 사용)
    public static String generateUniqueFilename(String originalFilename) {
        String extension = extractExtension(originalFilename);
        String uuid = UUID.randomUUID().toString();
        return uuid + "_" + originalFilename.replaceAll("\\s", ""); // 공백 제거
    }

}