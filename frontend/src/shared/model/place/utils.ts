import { CATEGORY_OPTIONS, EMOTION_OPTIONS } from './constants'

export function getCategoryLabel(id: number) {
  return CATEGORY_OPTIONS.find(opt => opt.id === id)?.label ?? '알 수 없음'
}

export function getEmotionLabel(id: number | null | undefined, options?: { allowNull?: false }): string
export function getEmotionLabel(id: number | null | undefined, options: { allowNull: true }): string | null
export function getEmotionLabel(
  id: number | null | undefined,
  options?: { allowNull?: boolean },
): string | null {
  const label = EMOTION_OPTIONS.find(opt => opt.id === id)?.label
  if (!label) {
    return options?.allowNull ? null : '알 수 없음'
  }
  return label
}

export function getEmotionDetail(id: number) {
  return EMOTION_OPTIONS.find(e => e.id === id) || {
    id: 0,
    label: '기타',
    icon: '🙂',
    theme: {
      main: 'text-gray-700',
      subtle: 'bg-gray-50',
      border: 'border-gray-200',
    },
  }
}
