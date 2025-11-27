package com.ssafy.backend.domain.ai.report.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Report {
	private Long id;
	private Long attractionId;
	private Boolean isPositive;
	private String content;
}
