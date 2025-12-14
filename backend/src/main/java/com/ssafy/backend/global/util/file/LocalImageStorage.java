package com.ssafy.backend.global.util.file;

import com.ssafy.backend.global.config.FileProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class LocalImageStorage implements ImageStorage {

    private final FileProperties fileProperties;

    @Override
    public void save(String filename, byte[] content) {
        try {
            Path uploadPath = Paths.get(fileProperties.dir()).toAbsolutePath().normalize();

            File targetFile = new File(uploadPath.toFile(), filename);

            File parentDir = targetFile.getParentFile();
            if (!parentDir.exists()) {
                parentDir.mkdirs();
            }

            try (FileOutputStream fos = new FileOutputStream(targetFile)) {
                fos.write(content);
            }
        } catch (Exception e) {
            throw new RuntimeException("파일 저장 실패", e);
        }
    }

}
