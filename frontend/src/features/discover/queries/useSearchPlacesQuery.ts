import type { Place } from '../types/domain'
import { useInfiniteQuery } from '@tanstack/vue-query'
import { getSearchPlacesOptions } from '../queries/options'
import { useDiscoverStore } from '../store'

export function useSearchPlacesQuery() {
  const store = useDiscoverStore()
  const { filter } = storeToRefs(store)

  const {
    data,
    fetchNextPage,
    hasNextPage,
    isFetchingNextPage,
    isLoading,
    isError,
    isFetching,
  } = useInfiniteQuery(
    computed(() => getSearchPlacesOptions(filter.value)),
  )

  const places = computed<Place[]>(() => {
    return data.value?.pages.flatMap(({ data }) => data) ?? []
  })

  const totalCount = computed(() => {
    return data.value?.pages[0]?.meta.totalCount ?? 0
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
