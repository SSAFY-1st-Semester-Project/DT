import { jwtDecode } from 'jwt-decode'
import { createRouter, createWebHistory } from 'vue-router'
import { authRoutes } from '@/features/auth/routes'
import { bookmarkRoutes } from '@/features/bookmark/routes'
import { diaryRoutes } from '@/features/diary/routes'
import { discoverRoutes } from '@/features/discover/routes'
import { memberRoutes } from '@/features/member/routes'
import { placeRoutes } from '@/features/place/routes'
import { useAuthStore } from '@/shared/model/auth/useAuthStore'

declare module 'vue-router' {
  interface RouteMeta {
    authorize?: 'GUEST' | 'USER' | 'ADMIN'
    hideLayout?: boolean
    hideFooter?: boolean
  }
}

const ROLES = {
  GUEST: 0,
  USER: 1,
  ADMIN: 2,
} as const

// --- Guards ---

function checkTokenExpiry(authStore: ReturnType<typeof useAuthStore>, to: any) {
  const { token } = authStore
  if (!token)
    return null

  try {
    const { exp } = jwtDecode<{ exp?: number }>(token)
    if (exp && exp < (Date.now() / 1000)) {
      authStore.logout()
      return to.path.startsWith('/login') ? null : `/login?redirect=${encodeURIComponent(to.fullPath)}`
    }
  }
  catch {
    authStore.logout()
    return to.path.startsWith('/login') ? null : `/login`
  }

  return null
}

function handleGuestRoute(role: UserRole, isLoggedIn: boolean) {
  if (role === 'GUEST' && isLoggedIn) {
    return '/'
  }
  return null
}

function handleProtected(role: UserRole, authStore: ReturnType<typeof useAuthStore>, path: string) {
  // 1. 로그인 여부 확인
  if (!authStore.isAuthenticated) {
    return `/login?redirect=${encodeURIComponent(path)}`
  }

  // 2. 권한 레벨 비교
  const userLevel = ROLES[authStore.user?.role || 'USER']
  const targetLevel = ROLES[role] || 0

  if (targetLevel > userLevel) {
    return '/'
  }
  return null
}

// --- Router Instance ---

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
    ...memberRoutes,
    ...bookmarkRoutes,
  ],
})

// --- Middleware logic ---

router.beforeEach((to, _from, next) => {
  const authStore = useAuthStore()
  const requiredRole = to.meta.authorize

  // 토큰 만료부터 체크해서 세션 동기화
  const tokenRedirect = checkTokenExpiry(authStore, to)
  if (tokenRedirect)
    return next(tokenRedirect)

  // 메타 정보 없으면 누구나 접근 가능한 페이지
  if (!requiredRole)
    return next()

  // GUEST 전용 페이지
  if (requiredRole === 'GUEST') {
    const guestRedirect = handleGuestRoute(requiredRole, authStore.isAuthenticated)
    if (guestRedirect)
      return next(guestRedirect)
    return next()
  }

  // 그 외 보호된 페이지들 (USER, ADMIN)
  const authRedirect = handleProtected(requiredRole, authStore, to.fullPath)
  if (authRedirect)
    return next(authRedirect)

  next()
})

export default router
