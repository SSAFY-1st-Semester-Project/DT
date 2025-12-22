import type { RouteRecordRaw } from 'vue-router'

export const diaryRoutes: RouteRecordRaw[] = [
  {
    path: '/diary/write',
    name: 'Write Diary',
    component: () => import('./ui/DiaryCreatePage.vue'),
    meta: {
      authorize: 'USER',
      hideFooter: true,
    },
  },
  {
    path: '/me/diary',
    name: 'My Diary',
    component: () => import('./ui/MyDiaryPage.vue'),
    meta: {
      authorize: 'USER',
    },
  },
]
