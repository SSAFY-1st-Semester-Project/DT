import type { Attraction, Diary, DiaryLog } from '../model/types'

export interface ActivityResponse {
  data: DiaryLog[]
}

export function getActivities(year: number, month: number) {
  return api<ActivityResponse>({
    url: 'diary/me/calendar',
    method: 'get',
    options: {
      searchParams: {
        year,
        month,
      },
    },
  })
}

export interface AttractionResponse {
  data: Attraction[]
}

export function getRecentAttractions() {
  return api<AttractionResponse>({
    url: 'attraction/recent',
  })
}

export function getPopularAttractions() {
  return api<AttractionResponse>({
    url: 'attraction/popular',
  })
}

interface DiariesResponse {
  data: Diary[]
}

export function getLatestDiaries() {
  return api<DiariesResponse>({
    url: 'diary/latest',
  })
}
