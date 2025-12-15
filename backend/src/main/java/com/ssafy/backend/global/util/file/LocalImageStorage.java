package com.ssafy.backend.global.util.file;

import com.ssafy.backend.global.config.FileProperties;
import com.ssafy.backend.global.exception.BusinessException;
import com.ssafy.backend.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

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
    public void save(String filename, byte[] content) {
        try {
            Path uploadPath = Paths.get(fileProperties.dir()).toAbsolutePath().normalize();

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path targetPath = uploadPath.resolve(filename).normalize();

            if (!targetPath.startsWith(uploadPath)) {
                throw new BusinessException(ErrorCode.FILE_UPLOAD_FAIL);
            }

            Files.write(targetPath, content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.FILE_UPLOAD_FAIL);
        }
    }

}
