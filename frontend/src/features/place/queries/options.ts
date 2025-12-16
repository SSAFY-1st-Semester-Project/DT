import type { AttractionDiary, PlaceDetail } from '../types/domain'
import type { AttractionDiaryDto, AttractionDiaryPageResponse, PlaceDetailDto, PlaceDetailResponse } from '../types/dto'
import { queryOptions } from '@tanstack/vue-query'
import { api } from '@/lib/api'
import { getCategoryLabel, getEmotionLabel } from '@/shared/model/place/utils'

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

    category: getCategoryLabel(dto.contentTypeId),
    emotion: getEmotionLabel(dto.emotionTypeId, { allowNull: true }),

    latitude: dto.latitude,
    longitude: dto.longitude,

    isBookmarked: dto.isBookmarked,
    bookmarkCount: dto.bookmarkCount,
  }
}

export function getPlaceDetailQueryOptions(placeId: number) {
  return queryOptions({
    queryKey: ['place', 'detail', placeId],

    queryFn: () => api<PlaceDetailResponse>({
      url: `attraction/${placeId}`,
      method: 'get',
    }),

    select: response => toPlaceDetailDomain(response.data),

    staleTime: 1000 * 60 * 10,

    enabled: !!placeId && !Number.isNaN(placeId),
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

export function getAttractionDiariesQueryOptions(placeId: number) {
  return queryOptions({
    queryKey: computed(() => ['place', 'detail', placeId, 'diary', 'preview'] as const),

    queryFn: async () => {
      const id = unref(placeId)

      const { data } = await api<AttractionDiaryPageResponse>({
        url: `/diary/attraction/${id}`,
        method: 'get',
        options: {
          searchParams: {
            page: 1,
            size: 2,
          },
        },
      })

      const pageData = data

      return {
        diaries: pageData.content.map(toAttractionDiaryDomain),
        hasNext: pageData.hasNext,
        totalCount: pageData.totalElements,
      }
    },
  })
}
