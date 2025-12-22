import { useQuery } from '@tanstack/vue-query'
import { getMyBookmarksQueryOptions } from './options'

export function useMyBookmarksQuery(
  page: Ref<number>,
  size: number = 9,
) {
  return useQuery(
    computed(() => getMyBookmarksQueryOptions(page, size)),
  )
}
