import type { DiaryLog } from './types'
import { keepPreviousData, useQuery } from '@tanstack/vue-query'
import { getActivities } from '../api'

export function useActivityCalendar() {
  const viewDate = ref(new Date())

  const currentYear = computed(() => viewDate.value.getFullYear())
  const currentMonth = computed(() => viewDate.value.getMonth() + 1)

  // 이번 달 여부 체크
  const isCurrentMonth = computed(() => {
    const now = new Date()
    return (
      viewDate.value.getFullYear() === now.getFullYear()
      && viewDate.value.getMonth() === now.getMonth()
    )
  })

  // 데이터 Fetching
  const { data, isPending } = useQuery({
    queryKey: ['activities', currentYear, currentMonth],
    queryFn: () => getActivities(currentYear.value, currentMonth.value),
    select: res => res.data,
    placeholderData: keepPreviousData,
  })

  // 달력 그리드 생성 로직
  const calendarDays = computed(() => {
    const year = currentYear.value
    const month = currentMonth.value
    const firstDayOfMonth = new Date(year, month - 1, 1)
    const lastDayOfMonth = new Date(year, month, 0)

    const startDayIndex = firstDayOfMonth.getDay()
    const totalDays = lastDayOfMonth.getDate()

    // 헬퍼: 날짜 키 생성
    const toDateKey = (dateSource: string | Date) => {
      const d = new Date(dateSource)
      const y = d.getFullYear()
      const m = String(d.getMonth() + 1).padStart(2, '0')
      const day = String(d.getDate()).padStart(2, '0')
      return `${y}-${m}-${day}`
    }

    const logMap = new Map<string, DiaryLog>()
    if (data.value) {
      data.value.forEach(item => logMap.set(toDateKey(item.visitDate), item))
    }

    const days: (DiaryLog | null)[] = []

    // 공백 채우기
    for (let i = 0; i < startDayIndex; i++) days.push(null)

    // 날짜 채우기
    for (let i = 1; i <= totalDays; i++) {
      const currentDayDate = new Date(year, month - 1, i)
      const dateKey = toDateKey(currentDayDate)
      days.push(logMap.get(dateKey) || { visitDate: dateKey, count: 0 })
    }

    return days
  })

  function moveMonth(offset: number) {
    if (offset > 0 && isCurrentMonth.value)
      return
    const newDate = new Date(viewDate.value)
    newDate.setMonth(newDate.getMonth() + offset)
    viewDate.value = newDate
  }

  return {
    currentYear,
    currentMonth,
    isCurrentMonth,
    calendarDays,
    isPending,
    moveMonth,
  }
}
