import { keepPreviousData, useQuery } from '@tanstack/vue-query'
import { storeToRefs } from 'pinia'
import { usePlaceMetadata } from '@/shared/model/usePlaceMetadata'
import { useDiscoverStore } from '../store'

export function useMapData() {
  const { getCategoryLabel, getEmotionLabel } = usePlaceMetadata()

  const store = useDiscoverStore()
  const { filters } = storeToRefs(store)

  return useQuery({
    queryKey: ['map-markers', filters],
    queryFn: () => getPlacesAll(unref(filters)),
    staleTime: 1000 * 60 * 5,
    placeholderData: keepPreviousData,
    select: ({ data }) => data.map(dto => mapDtoToPlace({ dto, getCategoryLabel, getEmotionLabel })),
  })
}
