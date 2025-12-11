package com.ssafy.backend.domain.bookmark.repository;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BookmarkRepository {

    void save(Long memberId, Long attractionId);
    void delete(Long memberId, Long attractionId);
    boolean existsByMemberIdAndAttractionId(Long memberId, Long attractionId);
    int countByAttractionId(Long attractionId);

}
