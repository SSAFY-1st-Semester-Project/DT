import type { SortBy } from '../model/types'
import { defineStore } from 'pinia'
import { computed, ref } from 'vue'

export const useDiscoverStore = defineStore('discover', () => {
  const currentAddress = ref('대전 유성구')

  const filters = ref({
    minLat: 37.70,
    maxLat: 37.85,
    minLng: 128.80,
    maxLng: 129.00,
    sortBy: 'popular' as SortBy,
    contentTypeIds: [] as number[],
    emotionTypeIds: [] as number[],
    keyword: '',
    onlyMine: false,
  })

  // Getters
  const activeCategoryCount = computed(() => filters.value.contentTypeIds.length)
  const activeEmotionCount = computed(() => filters.value.emotionTypeIds.length)

  // Actions
  function setMapBounds(bounds: { minLat: number, maxLat: number, minLng: number, maxLng: number }, address: string) {
    filters.value.minLat = bounds.minLat
    filters.value.maxLat = bounds.maxLat
    filters.value.minLng = bounds.minLng
    filters.value.maxLng = bounds.maxLng
    currentAddress.value = address
  }

  function setKeyword(keyword: string) {
    filters.value.keyword = keyword
  }

  function toggleOnlyMine() {
    filters.value.onlyMine = !filters.value.onlyMine
  }

  function setCategoryIds(ids: number[]) {
    filters.value.contentTypeIds = ids
  }

  function setEmotionIds(ids: number[]) {
    filters.value.emotionTypeIds = ids
  }

  function setSortBy(sortBy: SortBy) {
    filters.value.sortBy = sortBy
  }

  return {
    // State
    filters,
    currentAddress,

    // Getters
    activeCategoryCount,
    activeEmotionCount,

    // Actions
    setMapBounds,
    setKeyword,
    toggleOnlyMine,
    setCategoryIds,
    setEmotionIds,
    setSortBy,
  }
})
