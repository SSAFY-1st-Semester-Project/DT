package com.ssafy.backend.domain.bookmark.service;

import com.ssafy.backend.domain.bookmark.repository.BookmarkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

}
