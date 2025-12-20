import type { RouteRecordRaw } from 'vue-router'
import ContributePage from './ContributePage.vue'
import DiariesPage from './DiariesPage.vue'
import PlacePage from './PlacePage.vue'

export const placeRoutes: RouteRecordRaw[] = [
  {
    path: '/place/:id',
    component: PlacePage,
    props: true,
    meta: {
      authorize: 'USER',
    },
  },
  {
    path: '/place/:id/diary',
    component: DiariesPage,
    props: true,
    meta: {
      authorize: 'USER',
    },
  },
  {
    path: '/place/contribute',
    component: ContributePage,
    props: true,
    meta: {
      authorize: 'USER',
    },
  },
]
