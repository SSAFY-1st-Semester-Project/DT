import type { ApiResponse } from '@/lib/api'

export type ActivityResponse = ApiResponse<{
  visitDate: string
  count: number
}[]>

export type AttractionResponse = ApiResponse<{
  attractionId: number
  attractionName: string
  address: string
  photo: string
  bookmarkCount: number
}[]>

export type DiariesResponse = ApiResponse <{
  diaryId: number
  attractionName: string
  memberName: string
  visitDate: string
  photo: string
  content: string
}[]>
