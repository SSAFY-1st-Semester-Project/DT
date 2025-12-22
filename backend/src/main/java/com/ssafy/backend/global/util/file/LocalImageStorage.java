package com.ssafy.backend.global.util.file;

import com.ssafy.backend.global.config.FileProperties;
import com.ssafy.backend.global.exception.BusinessException;
import com.ssafy.backend.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class LocalImageStorage implements ImageStorage {
    private final FileProperties fileProperties;

    @Override
    public void save(String filename, MultipartFile file, ImageTarget target) {
        try {
            // 모든 이미지를 JPG로 변환하여 byte[]로 추출
            byte[] content = ImageUtils.convertToJpg(file);

            // 저장 경로 설정
            Path uploadPath = Paths.get(fileProperties.dir(), target.getDirectory())
                    .toAbsolutePath().normalize();

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 파일 저장
            Path targetPath = uploadPath.resolve(filename).normalize();
            Files.write(targetPath, content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

        } catch (Exception e) {
            // 변환 실패 or I/O 실패 모두 처리
            throw new BusinessException(ErrorCode.FILE_UPLOAD_FAIL);
        }
    }

    @Override
    public String getImageUrl(ImageTarget target, String filename, long timestamp) {
        String defaultUrl = fileProperties.baseUrl() + "/" + target.getDirectory() + "/" + filename;
        return defaultUrl + "?v=" + timestamp;
    }
}
