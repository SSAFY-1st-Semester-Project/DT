import type { Attraction, Diary } from '../types/domain'
import type { AttractionResponse, DiariesResponse } from '../types/dto'
import { queryOptions } from '@tanstack/vue-query'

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
