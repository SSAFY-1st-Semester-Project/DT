import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '@/features/auth/model/store'
import { authRoutes } from '@/features/auth/routes'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'Home',
      component: () => import('@/features/home/ui/HomePage.vue'),
      meta: { authRequired: true },
    },
    ...authRoutes,
  ],
})

router.beforeEach((to, _from, next) => {
  const authStore = useAuthStore()
  const isAuth = authStore.isAuthenticated

  // Guest-only pages
  if (to.meta.guestOnly && isAuth) {
    return next('/')
  }

  // Protected pages
  if (to.meta.authRequired && !isAuth) {
    return next(`/login?redirect=${to.fullPath}`)
  }

  // 3. 통과
  next()
})

export default router
