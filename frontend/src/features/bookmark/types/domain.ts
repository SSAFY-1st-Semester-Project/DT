import type { BookmarkedAttractionDto } from './dto'

export interface Bookmark {
  id: number
  name: string
  photo: string
  address: string
  count: number
}

export function toBookmarkDomain(dto: BookmarkedAttractionDto): Bookmark {
  return {
    id: dto.attractionId,
    name: dto.attractionName,
    photo: dto.photo,
    address: dto.address,
    count: dto.bookmarkCount,
  }
}
