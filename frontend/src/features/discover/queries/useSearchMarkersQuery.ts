import { useQuery } from '@tanstack/vue-query'
import { storeToRefs } from 'pinia'
import { useDiscoverStore } from '../store'
import { getSearchMarkersOptions } from './options'

export function useSearchMarkersQuery() {
  const store = useDiscoverStore()
  const { filter } = storeToRefs(store)

  return useQuery(computed(() => getSearchMarkersOptions(filter.value)))
}
