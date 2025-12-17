<script setup lang="ts">
import { computed } from 'vue'

export interface DiaryCardProps {
  diaryId: number
  photo: string
  content: string
  memberName: string
  visitDate: Date | string
  attractionName?: string
}

const props = defineProps<{
  diary: DiaryCardProps
}>()

const formattedDate = computed(() => {
  if (!props.diary.visitDate)
    return ''
  const date = new Date(props.diary.visitDate)
  return `${date.getFullYear()}.${String(date.getMonth() + 1).padStart(2, '0')}.${String(date.getDate()).padStart(2, '0')}`
})
</script>

<template>
  <div class="group flex flex-col gap-3 cursor-pointer w-full">
    <div class="relative aspect-4/3 overflow-hidden rounded-xl bg-gray-100">
      <img
        :src="diary.photo || 'https://via.placeholder.com/400x300'"
        alt="diary thumbnail"
        class="h-full w-full object-cover transition-transform duration-500 group-hover:scale-105"
        loading="lazy"
      >

      <div
        v-if="diary.attractionName"
        class="absolute bottom-2 left-2 bg-black/40 backdrop-blur-md px-2.5 py-1 rounded-full text-[11px] text-white font-medium flex items-center gap-1"
      >
        📍 {{ diary.attractionName }}
      </div>
    </div>

    <div class="flex flex-col gap-1.5 px-1">
      <p class="text-sm text-gray-800 font-medium leading-relaxed line-clamp-2">
        {{ diary.content }}
      </p>

      <div class="flex items-center gap-2 text-xs text-gray-500 mt-1">
        <span class="font-semibold text-gray-700">{{ diary.memberName }}</span>
        <span class="w-0.5 h-0.5 bg-gray-300 rounded-full" />
        <span>{{ formattedDate }}</span>
      </div>
    </div>
  </div>
</template>
