import type { RouteRecordRaw } from 'vue-router'

export const memberRoutes: RouteRecordRaw[] = [
  {
    path: '/me',
    name: 'Profile Page',
    component: () => import('./ui/ProfilePage.vue'),
    meta: { authorize: 'USER' },
  },
  {
    path: '/me/edit',
    name: 'Profile Edit Page',
    component: () => import('./ui/ProfileEditPage.vue'),
    meta: { authorize: 'USER' },
  },
]
