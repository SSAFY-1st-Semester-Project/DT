package com.ssafy.backend.domain.bookmark.repository;

import com.ssafy.backend.domain.bookmark.service.dto.response.BookmarkedAttractionInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BookmarkRepository {

    void save(Long memberId, Long attractionId);
    void delete(Long memberId, Long attractionId);
    boolean existsByMemberIdAndAttractionId(Long memberId, Long attractionId);
    int countByAttractionId(Long attractionId);
    List<BookmarkedAttractionInfo> findMyBookmarkedAttractions(Long memberId, int offset, int limit);
    long countBookmarkedAttractionsByMemberId(Long memberId);

}
