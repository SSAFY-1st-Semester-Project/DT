package com.ssafy.backend.domain.bookmark.service;

import com.ssafy.backend.domain.bookmark.repository.BookmarkRepository;
import com.ssafy.backend.domain.bookmark.service.dto.response.BookmarkedAttractionInfo;
import com.ssafy.backend.global.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;

    public void addBookmark(Long memberId, Long attractionId) {
        bookmarkRepository.save(memberId, attractionId);
    }

    public void deleteBookmark(Long memberId, Long attractionId) {
        bookmarkRepository.delete(memberId, attractionId);
    }

    public boolean isBookmarked(Long memberId, Long attractionId) {
        return bookmarkRepository.existsByMemberIdAndAttractionId(memberId, attractionId);
    }

    public int getBookmarkCount(Long attractionId) {
        return bookmarkRepository.countByAttractionId(attractionId);
    }

    @Transactional(readOnly = true)
    public PageResponse<BookmarkedAttractionInfo> getMyBookmarks(Long memberId, int page, int size) {
        int offset = (page - 1) * size;

        List<BookmarkedAttractionInfo> content = bookmarkRepository.findMyBookmarkedAttractions(memberId, offset, size);
        long totalElements = bookmarkRepository.countBookmarkedAttractionsByMemberId(memberId);

        return PageResponse.of(content, page, size, totalElements);
    }

}
