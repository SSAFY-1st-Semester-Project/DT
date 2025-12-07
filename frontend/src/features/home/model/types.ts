export interface DiaryLog {
  visitDate: string
  count: number
}

export interface Attraction {
  attractionId: number
  attractionName: string
  address: string
  photo: string
  sidoName: string
  gugunName: string
  isBookmarked: boolean
  bookmarkCount: number
}

export type SortOption = 'popular' | 'recent'

export interface Diary {
  diaryId?: number
  attractionId: number
  attractionName: string
  memberName: string
  visitDate: string
  photo: string
  content: string
}
