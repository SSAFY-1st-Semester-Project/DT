const CATEGORY_OPTIONS = [
  { id: 1, label: '관광지' },
  { id: 2, label: '맛집' },
  { id: 3, label: '숙소' },
  { id: 4, label: '문화시설' },
  { id: 5, label: '레포츠' },
  { id: 6, label: '쇼핑' },
] as const

const EMOTION_OPTIONS = [
  { id: 1, label: '✨ 흥미로운' },
  { id: 2, label: '🔥 활기찬' },
  { id: 3, label: '💖 로맨틱' },
  { id: 4, label: '☕ 차분한' },
  { id: 5, label: '📸 사진맛집' },
  { id: 6, label: '🌳 자연친화적' },
  { id: 7, label: '🤫 조용한' },
  { id: 8, label: '👨‍👩‍👧‍👦 가족과함께' },
] as const

export type CategoryId = typeof CATEGORY_OPTIONS[number]['id']
export type EmotionId = typeof EMOTION_OPTIONS[number]['id']

export function usePlaceMetadata() {
  function getCategoryLabel(id: number) {
    return CATEGORY_OPTIONS.find(opt => opt.id === id)?.label ?? '알 수 없음'
  }

  function getEmotionLabel(id: number) {
    return EMOTION_OPTIONS.find(opt => opt.id === id)?.label ?? '알 수 없음'
  }

  return {
    categoryOptions: CATEGORY_OPTIONS,
    emotionOptions: EMOTION_OPTIONS,
    getCategoryLabel,
    getEmotionLabel,
  }
}
