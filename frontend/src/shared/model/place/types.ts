import type { CATEGORY_OPTIONS, EMOTION_OPTIONS } from './constants'

export type CategoryId = typeof CATEGORY_OPTIONS[number]['id']
export type EmotionId = typeof EMOTION_OPTIONS[number]['id']
