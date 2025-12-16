import { CATEGORY_OPTIONS, EMOTION_OPTIONS } from './constants'

export function getCategoryLabel(id: number) {
  return CATEGORY_OPTIONS.find(opt => opt.id === id)?.label ?? '알 수 없음'
}

export function getEmotionLabel(id: number | null, options?: { allowNull?: false }): string
export function getEmotionLabel(id: number | null, options: { allowNull: true }): string | null
export function getEmotionLabel(id: number | null, options?: { allowNull?: boolean }): string | null {
  const label = EMOTION_OPTIONS.find(opt => opt.id === id)?.label

  if (!label) {
    return options?.allowNull ? null : '알 수 없음'
  }
  return label
}
