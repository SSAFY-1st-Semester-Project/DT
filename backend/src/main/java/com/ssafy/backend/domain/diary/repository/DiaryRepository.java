package com.ssafy.backend.domain.diary.repository;

import com.ssafy.backend.domain.diary.controller.dto.response.DiaryLatestResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DiaryRepository {
    List<DiaryLatestResponse> findLatestPublicDiaries(int limit);
}
