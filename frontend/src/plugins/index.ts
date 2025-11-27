import type { App } from 'vue'
import { QueryClient, VueQueryPlugin } from '@tanstack/vue-query'
import { createPinia } from 'pinia'
import { useAuthStore } from '@/features/auth/model/store'
import { setTokenProvider } from '@/lib/api/client'
import router from '@/router'

// Vue Query Client
export const queryClient = new QueryClient({
  defaultOptions: {
    queries: {
      retry: 1,
      refetchOnWindowFocus: false,
    },
  },
})

export function registerPlugins(app: App) {
  app.use(createPinia())
  app.use(router)
  app.use(VueQueryPlugin, { queryClient })

  initializeAuth()
  initializeAPIClient()
}

function initializeAuth() {
  const authStore = useAuthStore()
  setTokenProvider(() => authStore.token)
  authStore.initialize()
}

function initializeAPIClient() {
  const authStore = useAuthStore()
  setTokenProvider(() => authStore.token)
}
