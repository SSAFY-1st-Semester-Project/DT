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
