import { useQuery } from '@tanstack/vue-query'
import { getAttractionAnalysisQueryOptions } from './options'

export function useAttractionAnalysisQuery(placeId: MaybeRef<number>) {
  return useQuery(
    computed(() => {
      const id = unref(placeId)
      return getAttractionAnalysisQueryOptions(id)
    }),
  )
}
