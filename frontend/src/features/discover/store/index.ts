import type { SortBy } from '../model/types'
import { defineStore } from 'pinia'
import { computed, ref } from 'vue'

export const useDiscoverStore = defineStore('discover', () => {
  const currentAddress = ref('대전 유성구')

  const categoryOptions = ref([
    { id: 12, label: '관광지' },
    { id: 39, label: '맛집' },
    { id: 32, label: '숙소' },
    { id: 14, label: '문화시설' },
    { id: 28, label: '레포츠' },
    { id: 38, label: '쇼핑' },
  ])

  const emotionOptions = ref([
    { id: 1, label: '✨ 흥미로운' },
    { id: 2, label: '🔥 활기찬' },
    { id: 3, label: '💖 로맨틱' },
    { id: 4, label: '☕ 차분한' },
    { id: 5, label: '📸 사진맛집' },
    { id: 6, label: '🌳 자연친화적' },
    { id: 7, label: '🤫 조용한' },
    { id: 8, label: '👨‍👩‍👧‍👦 가족과함께' },
  ])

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
    categoryOptions,
    emotionOptions,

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
