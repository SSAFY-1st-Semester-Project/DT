import { storeToRefs } from 'pinia'
import { ref } from 'vue'
import { useDiscoverStore } from '../store'

export function useDiscoverDialogState() {
  const store = useDiscoverStore()
  const { filters } = storeToRefs(store)

  // 임시 선택 상태
  const tempCategoryIds = ref<number[]>([])
  const tempEmotionIds = ref<number[]>([])

  // Dialog 열릴 때 현재 Store 값으로 초기화
  function openCategoryDialog() {
    tempCategoryIds.value = [...filters.value.contentTypeIds]
  }

  function openEmotionDialog() {
    tempEmotionIds.value = [...filters.value.emotionTypeIds]
  }

  // 임시 상태 확인
  const isTempCategoryActive = (id: number) => tempCategoryIds.value.includes(id)
  const isTempEmotionActive = (id: number) => tempEmotionIds.value.includes(id)

  // 임시 상태 토글
  function toggleTempCategory(id: number) {
    if (tempCategoryIds.value.includes(id)) {
      tempCategoryIds.value = tempCategoryIds.value.filter(i => i !== id)
    }
    else {
      tempCategoryIds.value = [...tempCategoryIds.value, id]
    }
  }

  function toggleTempEmotion(id: number) {
    if (tempEmotionIds.value.includes(id)) {
      tempEmotionIds.value = tempEmotionIds.value.filter(i => i !== id)
    }
    else {
      tempEmotionIds.value = [...tempEmotionIds.value, id]
    }
  }

  // Submit: 임시 상태를 Store에 반영
  function handleCategorySubmit() {
    store.setCategoryIds(tempCategoryIds.value)
  }

  function handleEmotionSubmit() {
    store.setEmotionIds(tempEmotionIds.value)
  }

  return {
    // State
    tempCategoryIds,
    tempEmotionIds,

    // Helpers
    isTempCategoryActive,
    isTempEmotionActive,

    // Actions
    openCategoryDialog,
    openEmotionDialog,
    toggleTempCategory,
    toggleTempEmotion,
    handleCategorySubmit,
    handleEmotionSubmit,
  }
}
