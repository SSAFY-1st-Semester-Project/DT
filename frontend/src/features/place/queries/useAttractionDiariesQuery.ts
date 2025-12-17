import { useQuery } from '@tanstack/vue-query'
import { getAttractionDiariesQueryOptions } from './options'

export function useAttractionDiariesQuery(placeId: MaybeRef<number>, page: MaybeRef<number>, size: MaybeRef<number>) {
  return useQuery(
    computed(() => {
      return getAttractionDiariesQueryOptions(unref(placeId), unref(page), unref(size))
    }),
  )
}
