import type { Place } from '../types/domain'
import type { PlaceCursorParams, PlaceDto, PlaceSearchFilter, SearchPlacesRequest, SearchPlacesResponse } from '../types/dto'
import { infiniteQueryOptions, keepPreviousData, queryOptions } from '@tanstack/vue-query'

export function getSearchPlacesOptions(filter: PlaceSearchFilter) {
  const fetch = ({ pageParam }: { pageParam?: PlaceCursorParams }) => {
    const requestBody: SearchPlacesRequest = {
      ...filter,
      size: 3,
      ...(pageParam || {}),
    }

    return api<SearchPlacesResponse>({
      url: 'attraction/search',
      method: 'post',
      options: { json: requestBody },
    })
  }

  return infiniteQueryOptions({
    queryKey: ['attraction', 'search', filter],
    queryFn: fetch,
    select: data => ({
      pages: data.pages.map(page => ({
        data: page.data.content.map<Place>(toPlaceDomain),
        meta: page.data.meta,
      })),
      pageParams: data.pageParams,
    }),
    initialPageParam: undefined as PlaceCursorParams | undefined,
    getNextPageParam: (lastPage) => {
      const { hasNext, ...rest } = lastPage.data.meta
      return hasNext ? { ...rest, size: 3 } satisfies PlaceCursorParams : undefined
    },
    staleTime: 1000 * 60 * 5,
  })
}

export function getSearchMarkersOptions(filter: PlaceSearchFilter) {
  const requestBody: SearchPlacesRequest = {
    ...filter,
    size: 200,
  }

  const fetch = () => api<Pick<SearchPlacesResponse, 'data'>>({
    url: 'attraction/search',
    method: 'post',
    options: { json: requestBody },
  })

  return queryOptions({
    queryKey: ['attraction', 'search', filter, 'marker'],
    queryFn: fetch,
    select: (response) => {
      return {
        content: response.data.content.map<Place>(toPlaceDomain),
        meta: response.data.meta,
      }
    },
    placeholderData: keepPreviousData,
  })
}

function toPlaceDomain(dto: PlaceDto): Place {
  return {
    id: dto.attractionId,
    name: dto.name,
    image: dto.photo,
    address: dto.address,
    latitude: dto.latitude,
    longitude: dto.longitude,
    category: getCategoryLabel(dto.contentTypeId),
    emotion: getEmotionLabel(dto.emotionTypeId),
    isBookmarked: dto.isBookmarked,
    bookmarkCount: dto.bookmarkCount,
    diaryCount: dto.diaryCount,
  }
}
