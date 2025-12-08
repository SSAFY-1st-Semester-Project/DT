import type { Ref } from 'vue'
import type { DiscoverPlacesRequest, Place } from './types'
import { useInfiniteQuery } from '@tanstack/vue-query'
import { computed, unref } from 'vue'
import { getDiscoverPlaces } from '../api'

type SearchFilters = Omit<DiscoverPlacesRequest, 'lastCursorId' | 'lastName' | 'lastScore' | 'lastBookmarkCount' | 'size'>

export function useDiscoverPlaces(filters: Ref<SearchFilters>) {
  const fetchPlaces = async ({ pageParam }: { pageParam?: Partial<DiscoverPlacesRequest> }) => {
    const currentFilters = unref(filters)
    const requestBody: DiscoverPlacesRequest = {
      ...currentFilters,
      size: 3,
      ...(pageParam || {}),
    }
    return await getDiscoverPlaces(requestBody)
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
      if (!lastPage.meta.hasNext)
        return undefined
      return {
        lastCursorId: lastPage.meta.lastCursorId,
        lastName: lastPage.meta.lastName,
        lastScore: lastPage.meta.lastScore,
        lastBookmarkCount: lastPage.meta.lastBookmarkCount,
      }
    },

    staleTime: 1000 * 60 * 5,
  })

  // 3. 데이터 평탄화 (page.data만 추출)
  const places = computed<Place[]>(() => {
    return data.value?.pages.flatMap(page => page.data) || []
  })

  // 4. 전체 개수 (UI 표시용)
  const totalCount = computed(() => {
    // 첫 번째 페이지의 meta 정보를 보면 전체 개수를 알 수 있음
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
