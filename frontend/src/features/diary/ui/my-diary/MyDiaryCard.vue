<script setup lang="ts">
import type { MyDiary } from '@/features/diary/types/domain'
import { LockIcon, MapPinIcon, UnlockIcon } from 'lucide-vue-next'
import { RouterLink } from 'vue-router'

defineProps<{
  diary: MyDiary
}>()

// 날짜 포맷팅 헬퍼
const monthFormatter = new Intl.DateTimeFormat('en-US', { month: 'short' })
</script>

<template>
  <div class="flex flex-col md:flex-row gap-6 md:gap-10 py-12 border-b border-gray-100 last:border-0 group">
    <div class="shrink-0 flex md:flex-col items-center md:items-start gap-2 md:w-32">
      <div class="flex flex-col items-center md:items-start">
        <span class="text-3xl font-bold text-gray-900 font-serif leading-none">
          {{ diary.visitDate.getDate() }}
        </span>
        <span class="text-sm font-bold text-gray-400 uppercase tracking-wider mt-1">
          {{ monthFormatter.format(diary.visitDate) }}
        </span>
        <span class="text-xs text-gray-300 mt-0.5 font-medium">
          {{ diary.visitDate.getFullYear() }}
        </span>
      </div>
    </div>

    <div class="flex-1 min-w-0 space-y-6">
      <div class="flex items-center justify-between">
        <div class="flex items-center gap-2 text-indigo-600">
          <MapPinIcon class="w-4 h-4 shrink-0" />
          <RouterLink :to="`/place/${diary.placeId}`">
            <span class="text-sm font-bold truncate">{{ diary.placeName }}</span>
          </RouterLink>
          <span class="text-xs text-gray-400 hidden sm:inline-block truncate max-w-[200px]">
            · {{ diary.address }}
          </span>
        </div>

        <div class="flex items-center gap-1.5 px-2.5 py-1 rounded-full bg-gray-50 border border-gray-100 text-[11px] font-bold text-gray-500">
          <UnlockIcon v-if="diary.isPublic" class="w-3 h-3" />
          <LockIcon v-else class="w-3 h-3" />
          <span class="hidden sm:inline">{{ diary.isPublic ? '전체 공개' : '나만 보기' }}</span>
        </div>
      </div>

      <div v-if="diary.photo" class="w-full max-w-lg aspect-video rounded-xl overflow-hidden bg-gray-100 shadow-sm border border-gray-100">
        <img
          :src="diary.photo"
          class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-700 ease-out"
          loading="lazy"
          alt="diary photo"
        >
      </div>

      <div class="max-w-2xl">
        <p class="text-gray-800 leading-relaxed whitespace-pre-wrap text-[15px]">
          {{ diary.content }}
        </p>
      </div>
    </div>
  </div>
</template>
