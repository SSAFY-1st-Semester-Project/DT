import type { MaybeRef } from 'vue'
import type { MyBookmarkPageResponse } from '../types/dto'
import { keepPreviousData, queryOptions } from '@tanstack/vue-query'
import { toValue } from 'vue'
import { api } from '@/lib/api'
import { toBookmarkDomain } from '../types/domain'

export function getMyBookmarksQueryOptions(
  page: MaybeRef<number>,
  size: number,
) {
  return queryOptions({
    queryKey: ['bookmark', 'me', { page: toValue(page), size }] as const,

    queryFn: async () => {
      const currentPage = toValue(page)

      const response = await api<MyBookmarkPageResponse>({
        url: 'bookmark/me',
        options: {
          searchParams: {
            page: currentPage,
            size,
          },
        },
      })

      const pageData = response.data

      return {
        content: pageData.content.map(toBookmarkDomain),
        currentPage: pageData.currentPage,
        totalPages: pageData.totalPages,
        totalElements: pageData.totalElements,
        hasNext: pageData.hasNext,
        hasPrev: pageData.hasPrev,
      }
    },

    placeholderData: keepPreviousData,
  })
}
