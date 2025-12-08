export const SORT_OPTIONS = [
  { value: 'popular', label: '인기순' },
  { value: 'name', label: '이름순' },
] as const

export type SortBy = typeof SORT_OPTIONS[number]['value']

export type SearchFilters = Omit<DiscoverPlacesRequest, 'lastCursorId' | 'lastName' | 'lastBookmarkCount' | 'size'>

export interface PageParam {
  totalCount: number
  hasNext: boolean

  lastCursorId: number
  lastName: string
  lastBookmarkCount: number
}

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
  emotion: string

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
  sortBy: SortBy
  size: number

  lastCursorId?: number
  lastName?: string
  lastBookmarkCount?: number
}

export interface DiscoverPlacesResponse {
  data: {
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
  }[]
  meta: PageParam
}
