import { createRouter, createWebHistory } from 'vue-router'
import { authRoutes } from '@/features/auth/routes'
import { diaryRoutes } from '@/features/diary/routes'
import { discoverRoutes } from '@/features/discover/routes'
import { placeRoutes } from '@/features/place/routes'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'Home',
      component: () => import('@/features/home/ui/HomePage.vue'),
    },
    ...authRoutes,
    ...discoverRoutes,
    ...placeRoutes,
    ...diaryRoutes,
  ],
})

// Define role hierarchy
const roleLevels = {
  GUEST: 0,
  USER: 1,
  ADMIN: 2,
}

// Global navigation guard
router.beforeEach((to, _from, next) => {
  const requiredRole = to.meta.authorize

  // --- Public pages ---

  if (!requiredRole) {
    return next()
  }

  const authStore = useAuthStore()
  const isLoggedIn = authStore.isAuthenticated
  const userRole = authStore.user?.role || 'USER'

  // --- Guest-only pages ---

  if (requiredRole === 'GUEST') {
    if (isLoggedIn) {
      return next('/')
    }
    return next()
  }

  // --- Protected pages ---

  // Not logged in: Redirect to login page
  if (!isLoggedIn) {
    return next(`/login?redirect=${to.fullPath}`)
  }

  // Role not enough (TODO: Redirect to 403 page)
  if (roleLevels[requiredRole] > roleLevels[userRole]) {
    return next('/')
  }

  // OK
  next()
})

export default router
