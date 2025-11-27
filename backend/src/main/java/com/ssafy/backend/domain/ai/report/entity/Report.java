package com.ssafy.backend.domain.ai.report.entity;

import com.ssafy.backend.global.entity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Report extends BaseEntity {
	private Long id;
	private Long attractionId;
	private boolean isPositive;
	private String content;
}
