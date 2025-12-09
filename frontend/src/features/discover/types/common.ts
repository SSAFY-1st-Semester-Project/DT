export const SORT_OPTIONS = [
  { value: 'popular', label: '인기순' },
  { value: 'name', label: '이름순' },
] as const

export type SortBy = typeof SORT_OPTIONS[number]['value']
