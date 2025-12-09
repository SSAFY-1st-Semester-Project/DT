import type { DiaryLog } from '../types/domain'
import { useQuery } from '@tanstack/vue-query'
import { computed, ref } from 'vue'
import { getActivitiesOptions } from '../queries/options' // ✨ 여기서 가져옴

export function useActivityCalendarQuery() {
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

  // ✨ 데이터 Fetching (엄청 깔끔해짐!)
  // 반응형 인자(currentYear, currentMonth)가 바뀌면 쿼리도 자동 갱신되도록
  // computed로 감싸서 넘기는 것이 포인트야.
  const { data, isPending } = useQuery(
    computed(() => getActivitiesOptions(currentYear.value, currentMonth.value)),
  )

  // --- 달력 그리드 생성 로직 (기존과 동일하지만, data 타입이 깔끔하게 추론됨) ---
  const calendarDays = computed(() => {
    // data.value는 이제 ActivityResponse가 아니라 DiaryLog[] (select 옵션 덕분)
    const logs = data.value || []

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
    logs.forEach(item => logMap.set(toDateKey(item.visitDate), item))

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

    // Date 객체 복사해서 변경 (Reactivity Trigger)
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
