/* eslint-disable no-alert */
import type { CreateDiaryResponse } from '../types/dto'
import { useMutation, useQueryClient } from '@tanstack/vue-query'
import { useRouter } from 'vue-router'

export function useDiaryCreateMutation() {
  const queryClient = useQueryClient()
  const router = useRouter()

  return useMutation({
    mutationFn: async (formData: FormData) => {
      return api<CreateDiaryResponse>({
        url: '/diary',
        method: 'post',
        options: {
          body: formData,
        },
      })
    },
    onSuccess: (_data, variables) => {
      queryClient.invalidateQueries({ queryKey: ['diary'] })

      const visitDate = variables.get('visitDate') as string

      router.push({
        path: '/me/diary',
        query: { date: visitDate },
      })
    },
    onError: (error) => {
      console.error(error)
      alert('일기 작성 중 오류가 발생했습니다.')
    },
  })
}
