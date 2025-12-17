import type { RouteRecordRaw } from 'vue-router'
import DiaryListPage from './DiaryListPage.vue'
import PlaceDetailPage from './PlaceDetailPage.vue'

export const placeRoutes: RouteRecordRaw[] = [
  {
    path: '/place/:id',
    component: PlaceDetailPage,
    props: true,
  },
  {
    path: '/place/:id/diary',
    component: DiaryListPage,
    props: true,
  },
]
