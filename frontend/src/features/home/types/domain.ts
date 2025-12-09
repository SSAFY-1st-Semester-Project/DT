export type SortOption = 'popular' | 'recent'

export interface DiaryLog {
  visitDate: string
  count: number
}

export interface Attraction {
  attractionId: number
  attractionName: string
  address: string
  photo: string
  bookmarkCount: number
}

export interface Diary {
  diaryId: number
  attractionName: string
  memberName: string
  visitDate: string
  photo: string
  content: string
}
