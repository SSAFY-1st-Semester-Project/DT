package com.ssafy.backend.domain.region.entity;

import com.ssafy.backend.global.entity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class sido extends BaseEntity {
    private Long id;
    private String name;
    private int code;
}