export const CATEGORY_OPTIONS = [
  { id: 1, label: '관광지' },
  { id: 2, label: '맛집' },
  { id: 3, label: '숙소' },
  { id: 4, label: '문화시설' },
  { id: 5, label: '레포츠' },
  { id: 6, label: '쇼핑' },
] as const

export const EMOTION_OPTIONS = [
  {
    id: 1,
    label: '힐링/여유',
    icon: '🌿',
    theme: {
      main: 'text-green-700',
      subtle: 'bg-green-50',
      border: 'border-green-200',
    },
  },
  {
    id: 2,
    label: '신남/활기',
    icon: '🔥',
    theme: {
      main: 'text-orange-700',
      subtle: 'bg-orange-50',
      border: 'border-orange-200',
    },
  },
  {
    id: 3,
    label: '낭만/감성',
    icon: '💖',
    theme: {
      main: 'text-rose-700',
      subtle: 'bg-rose-50',
      border: 'border-rose-200',
    },
  },
  {
    id: 4,
    label: '성취감',
    icon: '🚩',
    theme: {
      main: 'text-blue-700',
      subtle: 'bg-blue-50',
      border: 'border-blue-200',
    },
  },
  {
    id: 5,
    label: '차분함/사색',
    icon: '☕',
    theme: {
      main: 'text-slate-700',
      subtle: 'bg-slate-50',
      border: 'border-slate-200',
    },
  },
  {
    id: 6,
    label: '경이로움',
    icon: '✨',
    theme: {
      main: 'text-purple-700',
      subtle: 'bg-purple-50',
      border: 'border-purple-200',
    },
  },
  {
    id: 7,
    label: '짜릿함/스릴',
    icon: '⚡',
    theme: {
      main: 'text-red-700',
      subtle: 'bg-red-50',
      border: 'border-red-200',
    },
  },
  {
    id: 8,
    label: '그리움/향수',
    icon: '🍂',
    theme: {
      main: 'text-stone-700',
      subtle: 'bg-stone-50',
      border: 'border-stone-200',
    },
  },
  {
    id: 9,
    label: '미식',
    icon: '🍽️',
    theme: {
      main: 'text-amber-700',
      subtle: 'bg-amber-50',
      border: 'border-amber-200',
    },
  },
] as const
