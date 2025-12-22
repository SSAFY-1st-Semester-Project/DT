import type { ApiResponse } from '@/lib/api'

export interface PlaceDetailDto {
  memberId: number
  attractionId: number
  contentTypeId: number
  emotionTypeId: number | null

  attractionName: string
  memberName: string
  photo: string
  overview: string
  address: string

  latitude: number
  longitude: number

  isBookmarked: boolean
  bookmarkCount: number
}

export type PlaceDetailResponse = ApiResponse<PlaceDetailDto>

export interface AttractionDiaryDto {
  diaryId: number
  memberId: number
  memberName: string
  visitDate: string
  photo: string
  content: string
}

export type AttractionDiaryPageResponse = ApiResponse<PageResponse<AttractionDiaryDto>>

export interface AttractionAnalysisDto {
  emotionTypeId: number
  content: string
  createdAt: string
}

export type AttractionAnalysisResponse = ApiResponse<AttractionAnalysisDto>

export interface PlaceCreateRequest {
  sidoCode: number
  gugunCode: number
  contentTypeId: number
  name: string
  overview: string
  address: string
  latitude: number
  longitude: number
}

export type AttractionCreateResponse = ApiResponse<{ id: number }>
