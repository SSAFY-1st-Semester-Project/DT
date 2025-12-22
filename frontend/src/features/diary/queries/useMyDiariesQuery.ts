import { useQuery } from '@tanstack/vue-query'
import { getMyDiariesQueryOptions } from './options'

export function useMyDiariesQuery(
  date: Ref<string | null>,
  page: Ref<number>,
  size: number = 10,
) {
  return useQuery(
    computed(() => getMyDiariesQueryOptions(date, page, size)),
  )
}
