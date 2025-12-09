import { CATEGORY_OPTIONS, EMOTION_OPTIONS } from './constants'

export function getCategoryLabel(id: number) {
  return CATEGORY_OPTIONS.find(opt => opt.id === id)?.label ?? '알 수 없음'
}

export function getEmotionLabel(id: number) {
  return EMOTION_OPTIONS.find(opt => opt.id === id)?.label ?? '알 수 없음'
}
