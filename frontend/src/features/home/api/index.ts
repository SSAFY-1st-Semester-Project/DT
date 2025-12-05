import type { DiaryLog } from '../model/types'

// 응답 데이터 타입 (Mock API 스펙과 일치)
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
