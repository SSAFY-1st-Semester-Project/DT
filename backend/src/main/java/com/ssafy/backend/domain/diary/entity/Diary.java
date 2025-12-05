package com.ssafy.backend.domain.diary.entity;

import com.ssafy.backend.global.entity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
public class Diary extends BaseEntity {
	private Long id;
	private Long memberId;
	private Long attractionId;
	private String photo;
    private String content;
    private LocalDate visitDate;
    private boolean isPublic;
	private boolean isAnalyzed;
}
