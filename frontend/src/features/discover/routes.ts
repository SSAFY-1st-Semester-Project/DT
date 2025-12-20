import type { RouteRecordRaw } from 'vue-router'

export const discoverRoutes: RouteRecordRaw[] = [
  {
    path: '/discover',
    name: 'Discover',
    component: () => import('./ui/DiscoverPage.vue'),
    meta: {
      authorize: 'USER',
    },
  },
]
