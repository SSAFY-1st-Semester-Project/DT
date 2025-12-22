import type { ApiResponse } from '@/lib/api'

export type ActivityResponse = ApiResponse<{
  visitDate: string
  count: number
}[]>

export interface CreateDiaryRequest {
  attractionId: number
  content: string
  visitDate: string
  isPublic: boolean
}

export type CreateDiaryResponse = ApiResponse<{
  diaryId: number
}>

export interface MyDiaryDto {
  diaryId: number
  attractionId: number
  attractionName: string
  address: string
  content: string
  visitDate: string
  photo: string
  isPublic: boolean
}

export type MyDiaryPageResponse = ApiResponse<PageResponse<MyDiaryDto>>
