package com.ssafy.backend.global.util.file;

import org.springframework.web.multipart.MultipartFile;

public interface ImageStorage {
    void save(String filename, MultipartFile file, ImageTarget target);
    String getImageUrl(ImageTarget target, String filename, long timestamp);
}