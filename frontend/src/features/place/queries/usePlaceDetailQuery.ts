import type { MaybeRef } from 'vue'
import { useQuery } from '@tanstack/vue-query'
import { computed, unref } from 'vue'
import { getPlaceDetailQueryOptions } from './options'

export function usePlaceDetailQuery(placeId: MaybeRef<number>) {
  return useQuery(
    computed(() => {
      const id = unref(placeId)
      return getPlaceDetailQueryOptions(id)
    }),
  )
}
