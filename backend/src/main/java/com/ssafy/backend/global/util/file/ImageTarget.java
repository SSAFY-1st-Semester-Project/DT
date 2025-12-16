package com.ssafy.backend.global.util.file;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ImageTarget {

    PROFILE("profile"),
    DIARY("diary");

    private final String directory;

    public String createPath(String filename) {
        return this.directory + "/" + filename;
    }
}