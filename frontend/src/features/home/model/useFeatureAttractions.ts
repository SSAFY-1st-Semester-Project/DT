import type { Ref } from 'vue'
import type { AttractionResponse } from '../api'
import type { Attraction, SortOption } from './types'
import type { APIError } from '@/lib/api'
import { useQuery } from '@tanstack/vue-query'
import { computed } from 'vue'
import { getPopularAttractions, getRecentAttractions } from '../api'

export function useFeaturedAttractions(sortOption: Ref<SortOption>) {
  const { data: popularData, isLoading: isPopularLoading } = useQuery<AttractionResponse, APIError, Attraction[]>({
    queryKey: ['attraction', 'featured', 'popular'],
    queryFn: getPopularAttractions,
    select: res => res.data,
  })

  const { data: recentData, isLoading: isRecentLoading } = useQuery<AttractionResponse, APIError, Attraction[]>({
    queryKey: ['attraction', 'featured', 'recent'],
    queryFn: getRecentAttractions,
    select: res => res.data,
  })

  const data = computed(() => {
    if (sortOption.value === 'popular')
      return popularData.value || []
    return recentData.value || []
  })

  const isLoading = computed(() => {
    if (sortOption.value === 'popular')
      return isPopularLoading.value
    return isRecentLoading.value
  })

  return {
    data,
    isLoading,
  }
}
