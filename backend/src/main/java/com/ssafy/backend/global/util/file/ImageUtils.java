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
    public static final String IMAGE_EXT = "jpg"; // 상수 통일

    // JPG 변환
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
                ImageIO.write(newImage, IMAGE_EXT, baos);
                return baos.toByteArray();
            }
        } catch (IOException e) {
            throw new BusinessException(ErrorCode.IMAGE_CONVERT_FAIL);
        }
    }

    // 랜덤 파일명 생성
    public static String generateUniqueFilename() {
        return UUID.randomUUID().toString() + "." + IMAGE_EXT;
    }
}