import { useQuery } from '@tanstack/vue-query'
import { getRecentDiariesOptions } from './options'

export function useLatestDiariesQuery() {
  return useQuery(getRecentDiariesOptions())
}
