import { useQuery } from '@tanstack/vue-query'
import { getLatestDiaries } from '../api'

export function useLatestDiaries() {
  const { data, isLoading } = useQuery({
    queryKey: ['diary', 'latest'],
    queryFn: getLatestDiaries,
    select: res => res.data,
  })

  return { data, isLoading }
}
