package com.ssafy.backend.domain.emotion.entity;

import com.ssafy.backend.global.entity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class EmotionType extends BaseEntity {
    private Long id;
    private String name;
}
