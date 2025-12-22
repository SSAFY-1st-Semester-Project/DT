import type { AttractionCreateResponse, PlaceCreateRequest } from '../types/dto'
import { useMutation } from '@tanstack/vue-query'
import { useRouter } from 'vue-router'

export function usePlaceCreateMutation() {
  const router = useRouter()

  return useMutation({
    mutationFn: async ({ data, file }: { data: PlaceCreateRequest, file: File }) => {
      const formData = new FormData()

      Object.entries(data).forEach(([key, value]) => {
        if (value !== null && value !== undefined) {
          formData.append(key, String(value))
        }
      })

      formData.append('photo', file)

      return await api<ApiResponse<AttractionCreateResponse>>({
        url: 'attraction',
        method: 'post',
        options: {
          body: formData,
        },
      })
    },

    onSuccess: (data) => {
      router.push(`/place/${data.data.attractionId}`)
    },

    onError: () => {
      // eslint-disable-next-line no-alert
      alert('여행지 등록에 실패했습니다.')
    },
  })
}
