package com.ssafy.backend.domain.bookmark.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Bookmark {
    private Long id;
    private Long memberId;
    private Long attractionId;
}
