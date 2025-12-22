package com.ssafy.backend.global.util.file;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ImageTarget {
    PROFILE("profile"),
    DIARY("diary"),
    ATTRACTION("attraction");

    private final String directory;
}