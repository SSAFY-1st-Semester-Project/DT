import type { SortOption } from '../types/domain'
import { useQuery } from '@tanstack/vue-query'
import { getPopularAttractionsOptions, getRecentAttractionsOptions } from './options'

export function useFeaturedAttractionsQuery(sortOption: Ref<SortOption>) {
  const queryOptions = computed(() => {
    return sortOption.value === 'recent'
      ? getRecentAttractionsOptions()
      : getPopularAttractionsOptions()
  })

  return useQuery(queryOptions)
}
