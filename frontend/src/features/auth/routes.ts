import type { RouteRecordRaw } from 'vue-router'
import Cookies from 'js-cookie'

export const authRoutes: RouteRecordRaw[] = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('./ui/LoginPage.vue'),
    meta: { authorize: 'GUEST', hideLayout: true },
  },
  {
    path: '/auth/callback',
    name: 'OAuthCallback',
    component: () => import('./ui/OAuthCallbackPage.vue'),
    meta: { authorize: 'GUEST', hideLayout: true },
    beforeEnter: async (to, _from, next) => {
      const accessToken = Cookies.get('accessToken')
      const { error } = to.query

      if (error || !accessToken) {
        next('/login')
        return
      }

      const authStore = useAuthStore()

      try {
        authStore.setAccessToken(accessToken as string)
        authStore.initialize()
        Cookies.remove('accessToken')
        next({ path: '/', replace: true })
      }
      catch {
        authStore.logout()
        next({ path: '/', replace: true })
      }
    },
  },
]
