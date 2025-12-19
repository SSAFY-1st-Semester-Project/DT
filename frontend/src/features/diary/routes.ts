import type { RouteRecordRaw } from 'vue-router'

export const diaryRoutes: RouteRecordRaw[] = [
  {
    path: '/diary/write',
    name: 'Write Diary',
    component: () => import('./ui/DiaryCreatePage.vue'),
  },
  {
    path: '/me/diary',
    name: 'My Diary',
    component: () => import('./ui/MyDiaryPage.vue'),
  },
]
