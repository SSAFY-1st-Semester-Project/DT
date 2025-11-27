import type { User } from './types'
import { defineStore } from 'pinia'
import { computed, ref } from 'vue'

export const useAuthStore = defineStore('auth', () => {
  const user = ref<User | null>(null)
  const token = ref<string | null>(localStorage.getItem('accessToken'))

  const isAuthenticated = computed(() => !!token.value)

  function setAccessToken(accessToken: string) {
    token.value = accessToken
    localStorage.setItem('accessToken', accessToken)
  }

  function setUser(userData: User) {
    user.value = userData
  }

  function logout() {
    user.value = null
    token.value = null
    localStorage.removeItem('accessToken')
  }

  async function initialize() {
    if (!token.value)
      return

    try {
      const userData = await authApi.getMe()
      user.value = userData
    }
    catch {
      logout()
    }
  }

  return {
    user,
    token,
    isAuthenticated,
    setAccessToken,
    setUser,
    logout,
    initialize,
  }
})
