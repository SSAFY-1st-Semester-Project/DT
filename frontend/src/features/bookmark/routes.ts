import type { RouteRecordRaw } from 'vue-router'

export const bookmarkRoutes: RouteRecordRaw[] = [
  {
    path: '/me/bookmark',
    name: 'My bookmarks',
    component: () => import('./ui/MyBookmarkPage.vue'),
    meta: {
      authorize: 'USER',
    },
  },
]
