export interface PlaceDetail {
  // 식별자 & 기본 정보
  id: number
  name: string
  image: string
  description: string
  address: string

  // 메타 정보
  categoryId: number
  emotionId: number | null
  registrantId: number
  registrantName: string
  registrantImage: string

  // 위치 정보
  latitude: number
  longitude: number

  // 인터랙션
  isBookmarked: boolean
  bookmarkCount: number
}

export interface AttractionDiary {
  diaryId: number
  memberId: number
  memberName: string
  visitDate: Date
  photo: string
  content: string
}

export interface AttractionDiaryPage {
  diaries: AttractionDiary[]
  hasNext: boolean
  totalCount: number
}

export interface AttractionAnalysis {
  emotionTypeId: number
  content: string
  createdAt: Date
}
