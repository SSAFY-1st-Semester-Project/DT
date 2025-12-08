import type { DiscoverPlacesRequest, Place } from './types'
import { useInfiniteQuery } from '@tanstack/vue-query'
import { usePlaceMetadata } from '@/shared/model/usePlaceMetadata'
import { getPlaces } from '../api'

type SearchFilters = Omit<DiscoverPlacesRequest, 'lastCursorId' | 'lastName' | 'lastBookmarkCount' | 'size'>

export function useDiscoverPlaces(filters: Ref<SearchFilters>) {
  const { getCategoryLabel, getEmotionLabel } = usePlaceMetadata()

  const fetchPlaces = ({ pageParam }: { pageParam?: Partial<DiscoverPlacesRequest> }) => {
    return getPlaces({ filters: unref(filters), pageParam })
  }

  const {
    data,
    fetchNextPage,
    hasNextPage,
    isFetchingNextPage,
    isLoading,
    isError,
    isFetching,
  } = useInfiniteQuery({
    queryKey: ['places', filters],
    queryFn: fetchPlaces,
    initialPageParam: undefined,
    getNextPageParam: (lastPage) => {
      return !lastPage.meta.hasNext ? undefined : lastPage.meta
    },
    staleTime: 1000 * 60 * 5,
  })

  const places = computed<Place[]>(() => {
    return data.value?.pages.flatMap((page) => {
      return page.data.map(dto => mapDtoToPlace({ dto, getCategoryLabel, getEmotionLabel }))
    }) ?? []
  })

  const totalCount = computed(() => {
    return data.value?.pages[0]?.meta.totalCount || 0
  })

  return {
    places,
    totalCount,
    fetchNextPage,
    hasNextPage,
    isFetchingNextPage,
    isLoading,
    isError,
    isFetching,
  }
}
