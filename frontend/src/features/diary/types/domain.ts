import type { MyDiaryDto } from './dto'

export interface DiaryLog {
  visitDate: string
  count: number
}

export interface MyDiary {
  id: number
  placeId: number
  placeName: string
  address: string
  content: string
  visitDate: Date
  photo: string
  isPublic: boolean
}

export function toMyDiaryDomain(dto: MyDiaryDto): MyDiary {
  return {
    id: dto.diaryId,
    placeId: dto.attractionId,
    placeName: dto.attractionName,
    address: dto.address,
    content: dto.content,
    visitDate: new Date(dto.visitDate),
    photo: dto.photo,
    isPublic: dto.isPublic,
  }
}

export interface PlaceBasic {
  id: number
  name: string
}
