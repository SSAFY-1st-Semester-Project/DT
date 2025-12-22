import type { SortBy } from './common'
import type { ApiResponse } from '@/lib/api'

// Request

export interface SearchPlacesRequest extends PlaceSearchFilter, PlaceCursorParams {}

export interface PlaceSearchFilter {
  minLat: number
  maxLat: number
  minLng: number
  maxLng: number

  contentTypeIds: number[]
  keyword: string
  emotionTypeIds: number[]
  onlyMine: boolean

  sortBy: SortBy
}

export interface PlaceCursorParams {
  size: number
  lastCursorId?: number
  lastName?: string
  lastBookmarkCount?: number
}

// Response

export interface PlaceDto {
  attractionId: number

  photo: string
  name: string
  address: string

  latitude: number
  longitude: number

  contentTypeId: number
  emotionTypeId: number

  isBookmarked: boolean
  bookmarkCount: number
  diaryCount: number
}

export interface CursorMeta {
  totalCount: number
  hasNext: boolean

  lastCursorId: number
  lastName: string
  lastBookmarkCount: number
}

export type SearchPlacesResponse = ApiResponse<{ content: PlaceDto[], meta: CursorMeta }>
