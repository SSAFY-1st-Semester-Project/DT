package com.ssafy.backend.domain.diary.entity;

import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Diary {
	private Long id;
	private Long memberId;
	private Long attractionId;
	private String photo;
    private String content;
    private LocalDate visitDate;
    private Boolean isPublic;
}
