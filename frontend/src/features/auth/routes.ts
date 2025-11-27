import type { RouteRecordRaw } from 'vue-router'

export const authRoutes: RouteRecordRaw[] = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('./ui/LoginPage.vue'),
    meta: { guestOnly: true },
  },
  {
    path: '/auth/callback',
    name: 'OAuthCallback',
    component: () => import('./ui/OAuthCallback.vue'),
    meta: { layout: 'empty' },
  },
]
