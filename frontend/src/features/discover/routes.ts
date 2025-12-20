import type { RouteRecordRaw } from 'vue-router'

export const discoverRoutes: RouteRecordRaw[] = [
  {
    path: '/place',
    name: 'Discover',
    component: () => import('./ui/DiscoverPage.vue'),
    meta: {
      authorize: 'USER',
      hideFooter: true,
    },
  },
]
