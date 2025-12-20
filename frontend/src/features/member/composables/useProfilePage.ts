/* eslint-disable no-alert */
/* eslint-disable no-console */

import { useQueryClient } from '@tanstack/vue-query'
import { storeToRefs } from 'pinia'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/shared/model/auth/useAuthStore'

export function useProfilePage() {
  const router = useRouter()
  const authStore = useAuthStore()
  const queryClient = useQueryClient()

  // State
  const { user } = storeToRefs(authStore)

  // Actions
  function handleEditProfile() {
    console.log('프로필 수정 로직')
    // router.push('/me/edit')
  }

  function handleAppSetting() {
    alert('추후 개발 예정입니다.')
  }

  async function handleLogout() {
    const confirmed = confirm('정말 로그아웃 하시겠습니까?')
    if (!confirmed)
      return

    authStore.logout()
    queryClient.clear()
    await router.replace('/')
  }

  return {
    user,
    handleEditProfile,
    handleAppSetting,
    handleLogout,
  }
}
