import type { RouteRecordRaw } from 'vue-router'
import PlaceDetailPage from './PlaceDetailPage.vue'

export const placeRoutes: RouteRecordRaw[] = [
  {
    path: '/place/:id',
    component: PlaceDetailPage,
    props: true,
  },
]
