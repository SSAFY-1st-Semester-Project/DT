import type { SortBy } from '../types/common'
import { defineStore } from 'pinia'
import { computed, ref } from 'vue'

export const useDiscoverStore = defineStore('discover', () => {
  const currentAddress = ref('대전 유성구')

  const filter = ref({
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
  const activeCategoryCount = computed(() => filter.value.contentTypeIds.length)
  const activeEmotionCount = computed(() => filter.value.emotionTypeIds.length)

  // Actions
  function setMapBounds(bounds: { minLat: number, maxLat: number, minLng: number, maxLng: number }, address: string) {
    filter.value.minLat = bounds.minLat
    filter.value.maxLat = bounds.maxLat
    filter.value.minLng = bounds.minLng
    filter.value.maxLng = bounds.maxLng
    currentAddress.value = address
  }

  function setKeyword(keyword: string) {
    filter.value.keyword = keyword
  }

  function toggleOnlyMine() {
    filter.value.onlyMine = !filter.value.onlyMine
  }

  function setCategoryIds(ids: number[]) {
    filter.value.contentTypeIds = ids
  }

  function setEmotionIds(ids: number[]) {
    filter.value.emotionTypeIds = ids
  }

  function setSortBy(sortBy: SortBy) {
    filter.value.sortBy = sortBy
  }

  return {
    // State
    filter,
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
