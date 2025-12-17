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

// "서울", "서울특별시" -> 1 (sidoId)
export function findSidoIdByCode(code: string): number | null {
  if (!code)
    return null
  const prefix = code.substring(0, 2)
  const found = SIDO_OPTIONS.find(sido => sido.adminCode === prefix)
  return found ? found.code : null
}

// "동작구", sidoId: 1 -> gugunId
export function findGugunId(regionName: string, sidoId: number): number | null {
  if (!regionName || !sidoId)
    return null
  const found = GUGUN_OPTIONS.find(gugun =>
    gugun.sidoCode === sidoId && regionName.includes(gugun.name),
  )
  return found ? found.code : null
}
