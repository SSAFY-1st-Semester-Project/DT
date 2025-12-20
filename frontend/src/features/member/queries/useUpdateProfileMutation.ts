import type { UpdateProfileRequest, UpdateProfileResponse } from '../types/dto'
import { useMutation, useQueryClient } from '@tanstack/vue-query'
import { useAuthStore } from '@/shared/model/auth/useAuthStore'

export function useUpdateProfileMutation() {
  const queryClient = useQueryClient()
  const authStore = useAuthStore()

  return useMutation({
    mutationFn: (params: UpdateProfileRequest) => updateProfile(params),

    onSuccess: (updatedUser) => {
      authStore.updateUser(updatedUser)
      queryClient.invalidateQueries({ queryKey: ['member'] })
    },

    onError: (error) => {
      console.error('프로필 수정 실패:', error)
    },
  })
}

async function updateProfile(params: UpdateProfileRequest) {
  const formData = new FormData()

  formData.append('name', params.name)

  if (params.profileImage) {
    formData.append('profileImage', params.profileImage)
  }

  const response = await api<UpdateProfileResponse>({
    url: 'member/me',
    method: 'patch',
    options: {
      body: formData,
    },
  })

  return response.data
}
