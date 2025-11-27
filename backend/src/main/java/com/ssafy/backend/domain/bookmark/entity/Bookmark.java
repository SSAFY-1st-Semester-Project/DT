package com.ssafy.backend.domain.bookmark.entity;

import com.ssafy.backend.global.entity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Bookmark extends BaseEntity {
    private Long id;
    private Long memberId;
    private Long attractionId;
}
