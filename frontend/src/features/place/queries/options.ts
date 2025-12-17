import type { AttractionAnalysis, AttractionDiary, PlaceDetail } from '../types/domain'
import type { AttractionAnalysisDto, AttractionAnalysisResponse, AttractionDiaryDto, AttractionDiaryPageResponse, PlaceDetailDto, PlaceDetailResponse } from '../types/dto'
import { keepPreviousData, queryOptions } from '@tanstack/vue-query'
import { api, APIError } from '@/lib/api'

export function toPlaceDetailDomain(dto: PlaceDetailDto): PlaceDetail {
  return {
    id: dto.attractionId,

    registrantId: dto.memberId,
    registrantName: dto.memberName,
    registrantImage: getProfileImageUrl(dto.memberId),

    name: dto.attractionName,
    image: dto.photo || '',
    description: dto.overview,
    address: dto.address,

    categoryId: dto.contentTypeId,
    emotionId: dto.emotionTypeId,

    latitude: dto.latitude,
    longitude: dto.longitude,

    isBookmarked: dto.isBookmarked,
    bookmarkCount: dto.bookmarkCount,
  }
}

export function getPlaceDetailQueryOptions(placeId: number) {
  return queryOptions({
    queryKey: computed(() => ['place', 'detail', placeId]),

    queryFn: async () => {
      return api<PlaceDetailResponse>({
        url: `attraction/${placeId}`,
        method: 'get',
      })
    },

    select: response => toPlaceDetailDomain(response.data),
    staleTime: 1000 * 60 * 10,
    enabled: computed(() => {
      return !!placeId && !Number.isNaN(placeId)
    }),
  })
}

function toAttractionDiaryDomain(dto: AttractionDiaryDto): AttractionDiary {
  return {
    diaryId: dto.diaryId,
    memberId: dto.memberId,
    memberName: dto.memberName,
    visitDate: new Date(dto.visitDate),
    photo: dto.photo,
    content: dto.content,
  }
}

export function toAttractionAnalysis(dto: AttractionAnalysisDto): AttractionAnalysis {
  return {
    emotionTypeId: dto.emotionTypeId,
    content: dto.content,
    createdAt: new Date(dto.createdAt),
  }
}

export function getAttractionAnalysisQueryOptions(placeId: number) {
  return queryOptions({
    queryKey: computed(() => ['place', 'detail', placeId, 'analysis'] as const),

    queryFn: async () => {
      try {
        return await api<AttractionAnalysisResponse>({
          url: `/attraction/${placeId}/report`,
          method: 'get',
        })
      }
      catch (error) {
        if (error instanceof APIError && error.status === 404) {
          return null
        }
        throw error
      }
    },

    select: (response) => {
      if (!response || !response.data)
        return null
      return toAttractionAnalysis(response.data)
    },

    staleTime: 1000 * 60 * 10,

    enabled: computed(() => !!placeId && !Number.isNaN(placeId)),

    retry: (failureCount, error) => {
      if (error instanceof APIError && error.status === 404) {
        return false
      }
      return failureCount < 3
    },
  })
}

export function getAttractionDiariesQueryOptions(placeId: number, page: number, size: number) {
  return queryOptions({
    queryKey: ['place', 'diaries', 'list', placeId, { page, size }] as const,

    queryFn: async () => {
      const { data } = await api<AttractionDiaryPageResponse>({
        url: `/diary/attraction/${placeId}`,
        method: 'get',
        options: {
          searchParams: { page, size },
        },
      })

      return {
        content: data.content.map(toAttractionDiaryDomain),
        currentPage: data.currentPage,
        totalPages: data.totalPages,
        totalElements: data.totalElements,
        hasNext: data.hasNext,
        hasPrev: data.hasPrev,
        size: data.size,
      }
    },

    placeholderData: keepPreviousData,
    enabled: !!placeId && !Number.isNaN(placeId),
  })
}
