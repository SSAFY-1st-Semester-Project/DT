import type { MaybeRef } from 'vue'
import type { MyDiaryPageResponse } from '../types/dto'
import { keepPreviousData, queryOptions } from '@tanstack/vue-query'
import { toValue } from 'vue'
import { api } from '@/lib/api'
import { toMyDiaryDomain } from '../types/domain'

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
            ...(currentDate ? { date: currentDate } : {}),
          },
        },
      })

      console.log('API Response:', response)

      const data = response.data

      return {
        ...data,
        content: data.content.map(toMyDiaryDomain),
      }
    },

    placeholderData: keepPreviousData,
  })
}
