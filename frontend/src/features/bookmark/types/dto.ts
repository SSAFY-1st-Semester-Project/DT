import type { ApiResponse, PageResponse } from '@/lib/api'

export interface BookmarkedAttractionDto {
  attractionId: number
  attractionName: string
  photo: string
  address: string
  bookmarkCount: number
}

export type MyBookmarkPageResponse = ApiResponse<PageResponse<BookmarkedAttractionDto>>
