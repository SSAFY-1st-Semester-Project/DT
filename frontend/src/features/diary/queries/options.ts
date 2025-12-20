import type { MaybeRef } from 'vue'
import type { DiaryLog } from '../types/domain'
import type { ActivityResponse, MyDiaryPageResponse } from '../types/dto'
import { keepPreviousData, queryOptions } from '@tanstack/vue-query'
import { toValue } from 'vue'
import { api } from '@/lib/api'
import { toMyDiaryDomain } from '../types/domain'

export function getActivitiesOptions(year: number, month: number) {
  const fetch = () => api<ActivityResponse>({
    url: 'diary/me/calendar',
    options: {
      searchParams: { year, month },
    },
  })

  return queryOptions({
    queryKey: ['diary', 'me', 'calendar', year, month],
    queryFn: fetch,
    select: response => response.data.map<DiaryLog>(item => item satisfies DiaryLog),
    staleTime: 1000 * 60 * 5,
  })
}

export function getMyDiariesQueryOptions(
  date: MaybeRef<string | null>,
  page: MaybeRef<number>,
  size: number,
) {
  return queryOptions({
    queryKey: ['diary', 'me', { date: toValue(date), page: toValue(page), size }] as const,

    queryFn: async () => {
      const currentPage = toValue(page)
      const currentDate = toValue(date)

      // 1. API 요청
      const response = await api<MyDiaryPageResponse>({
        url: 'diary/me',
        method: 'get',
        options: {
          searchParams: {
            page: currentPage,
            size,
            date: currentDate ?? new Date().toISOString(),
          },
        },
      })

      const data = response.data

      return {
        ...data,
        content: data.content.map(toMyDiaryDomain),
      }
    },

    placeholderData: keepPreviousData,
  })
}
