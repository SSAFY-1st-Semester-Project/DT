export interface ActivityResponse {
  data: {
    visitDate: string
    count: number
  }[]
}

export interface AttractionResponse {
  data: {
    attractionId: number
    attractionName: string
    address: string
    photo: string
    bookmarkCount: number
  }[]
}

export interface DiariesResponse {
  data: {
    diaryId: number
    attractionName: string
    memberName: string
    visitDate: string
    photo: string
    content: string
  }[]
}
