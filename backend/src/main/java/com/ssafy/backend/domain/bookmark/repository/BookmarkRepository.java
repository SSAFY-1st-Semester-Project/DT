package com.ssafy.backend.domain.bookmark.repository;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BookmarkRepository {
    boolean existsByMemberIdAndAttractionId(Long memberId, Long attractionId);
    int countByAttractionId(Long attractionId);
}
