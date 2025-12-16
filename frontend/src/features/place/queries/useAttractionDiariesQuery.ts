import { useQuery } from '@tanstack/vue-query'
import { getAttractionDiariesQueryOptions } from './options'

export function useAttractionDiariesQuery(placeId: MaybeRef<number>) {
  return useQuery(
    computed(() => {
      const id = unref(placeId)
      return getAttractionDiariesQueryOptions(id)
    }),
  )
}
