import type { MaybeRef } from 'vue'
import type { PlaceDetailResponse } from '../types/dto'
import { useMutation, useQueryClient } from '@tanstack/vue-query'
import { unref } from 'vue'
import { api } from '@/lib/api'

export function useBookmarkMutation(placeId: MaybeRef<number>) {
  const queryClient = useQueryClient()

  return useMutation({
    mutationFn: async (isBookmarked: boolean) => {
      const id = unref(placeId)

      if (isBookmarked) {
        return api<PlaceDetailResponse>({
          url: `bookmark/attraction/${id}`,
          method: 'delete',
        })
      }
      else {
        return api<PlaceDetailResponse>({
          url: `bookmark/attraction/${id}`,
          method: 'post',
        })
      }
    },

    onMutate: async (isBookmarked) => {
      const id = unref(placeId)
      const queryKey = ['place', 'detail', id]

      await queryClient.cancelQueries({ queryKey })

      const previousData = queryClient.getQueryData(queryKey)

      queryClient.setQueryData<PlaceDetailResponse>(queryKey, (oldData) => {
        if (!oldData || !oldData.data)
          return oldData

        return {
          ...oldData,
          data: {
            ...oldData.data,
            isBookmarked: !isBookmarked,
          },
        }
      })

      return { previousData }
    },

    onError: (_error, _variables, context) => {
      const id = unref(placeId)
      const queryKey = ['place', 'detail', id]

      if (context?.previousData) {
        queryClient.setQueryData(queryKey, context.previousData)
      }

      // eslint-disable-next-line no-alert
      alert('잠시 후 다시 시도해주세요.')
    },

    onSettled: () => {
      const id = unref(placeId)
      queryClient.invalidateQueries({ queryKey: ['place', 'detail', id] })
    },
  })
}
