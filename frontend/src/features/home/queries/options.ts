import type { Attraction, Diary, DiaryLog } from '../types/domain'
import type { ActivityResponse, AttractionResponse, DiariesResponse } from '../types/dto'
import { queryOptions } from '@tanstack/vue-query'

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

export function getRecentAttractionsOptions() {
  return queryOptions({
    queryKey: ['attraction', 'recent'],
    queryFn: () => api<AttractionResponse>({ url: 'attraction/recent' }),
    select: res => res.data.map<Attraction>(item => item satisfies Attraction),
    staleTime: 1000 * 60 * 10,
  })
}

export function getPopularAttractionsOptions() {
  return queryOptions({
    queryKey: ['attraction', 'popular'],
    queryFn: () => api<AttractionResponse>({ url: 'attraction/popular' }),
    select: res => res.data.map<Attraction>(item => item satisfies Attraction),
    staleTime: 1000 * 60 * 10,
  })
}

export function getRecentDiariesOptions() {
  return queryOptions({
    queryKey: ['diaries', 'latest'],
    queryFn: () => api<DiariesResponse>({ url: 'diary/latest' }),
    select: res => res.data.map<Diary>(item => item satisfies Diary),
    staleTime: 1000 * 60 * 10,
  })
}
