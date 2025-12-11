package com.ssafy.backend.domain.attraction;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Arrays;

public enum SortType {
    POPULAR("popular"),
    NAME("name");

    private final String text;

    SortType(String text) {
        this.text = text;
    }

    @JsonCreator
    public static SortType from(String text) {
        return Arrays.stream(SortType.values())
                .filter(type -> type.text.equalsIgnoreCase(text))
                .findFirst()
                .orElse(POPULAR);
    }

    @JsonValue
    public String getText() {
        return text;
    }
}