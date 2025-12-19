/* eslint-disable no-alert */
import type { CreateDiaryRequest, CreateDiaryResponse } from '../types/dto'
import { useMutation, useQueryClient } from '@tanstack/vue-query'
import { useRouter } from 'vue-router'

export function useDiaryCreateMutation() {
  const queryClient = useQueryClient()
  const router = useRouter()

  return useMutation({
    mutationFn: async (params: { data: CreateDiaryRequest, file?: File | null }) => {
      const formData = new FormData()

      const jsonBlob = new Blob([JSON.stringify(params.data)], {
        type: 'application/json',
      })
      formData.append('data', jsonBlob)

      if (params.file) {
        formData.append('file', params.file)
      }

      return api<CreateDiaryResponse>({
        url: '/diary',
        method: 'post',
        options: {
          body: formData,
        },
      })
    },
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['diary'] })
      alert('일기가 등록되었습니다.')
      router.push('/diary')
    },
    onError: (error) => {
      console.error(error)
      alert('오류가 발생했습니다.')
    },
  })
}
