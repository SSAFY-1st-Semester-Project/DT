export const SORT_OPTIONS = [
  { value: 'popular', label: '인기순' },
  { value: 'name', label: '이름순' },
] as const

export type SortBy = typeof SORT_OPTIONS[number]['value']

export interface Place {
  id: number

  // Info
  image: string
  name: string
  address: string

  // Map API
  latitude: number
  longitude: number

  // Tags
  category: string
  emotions: string[]

  // Meta
  isBookmarked: boolean
  bookmarkCount: number
  diaryCount: number
}

export interface DiscoverPlacesRequest {
  // Boundary
  minLat: number
  maxLat: number
  minLng: number
  maxLng: number

  // Filter
  contentTypeIds?: number[]
  keyword?: string
  emotionTypeIds?: number[]
  onlyMine?: boolean

  // Sort & Cursor
  sortBy: 'popular' | 'name' | 'emotion'
  size: number

  lastCursorId?: number
  lastName?: string
  lastScore?: number
  lastBookmarkCount?: number
}

export interface DiscoverPlacesResponse {
  data: Place[]
  meta: {
    totalCount: number
    hasNext: boolean

    lastCursorId: number
    lastName: string
    lastScore: number
    lastBookmarkCount: number
  }
}
