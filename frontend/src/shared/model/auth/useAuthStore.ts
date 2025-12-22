import type { User } from './types'

function getMe() {
  return api<ApiResponse<User>>({
    url: 'member/me',
    method: 'get',
  })
}

export const useAuthStore = defineStore('auth', () => {
  const user = ref<User | null>(null)
  const token = ref<string | null>(localStorage.getItem('accessToken'))

  const isAuthenticated = computed(() => !!token.value)
  const isInitialized = ref(false)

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
    if (!token.value) {
      isInitialized.value = true
      return
    }

    try {
      const userData = await getMe()
      user.value = userData.data
    }
    catch {
      logout()
    }

    isInitialized.value = true
  }

  function updateUser(updatedData: User) {
    if (user) {
      user.value = updatedData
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
    isInitialized,
    updateUser,
  }
})
