<script setup lang="ts">
import { useAttractionAnalysisQuery } from '../../queries/useAttractionAnalysisQuery'

const props = defineProps<{
  placeId: number
}>()

const { data, isLoading } = useAttractionAnalysisQuery(computed(() => props.placeId))

// 날짜 포맷팅
const formattedDate = computed(() => {
  if (!data.value?.createdAt)
    return ''
  const d = new Date(data.value.createdAt)
  return `${d.getFullYear()}.${d.getMonth() + 1}.${d.getDate()}`
})

// 현재 데이터의 감정 테마 정보 찾기
const emotion = computed(() => {
  const id = data.value?.emotionTypeId
  const found = EMOTION_OPTIONS.find(e => e.id === id)

  return found || {
    label: '알 수 없음',
    icon: '🤔',
    theme: {
      main: 'text-gray-700',
      subtle: 'bg-gray-50',
      border: 'border-gray-200',
    },
  }
})
</script>

<template>
  <div
    v-if="isLoading"
    class="mt-12 rounded-2xl p-6 sm:p-8 border border-gray-100 bg-white animate-pulse"
  >
    <div class="flex flex-wrap items-center justify-between gap-3 mb-6">
      <div class="flex items-center gap-3">
        <div class="h-4 w-24 bg-gray-200 rounded" />
        <div class="h-6 w-20 bg-gray-200 rounded-full" />
      </div>

      <div class="h-3 w-16 bg-gray-200 rounded" />
    </div>

    <div class="flex flex-col gap-2.5">
      <div class="h-5 w-full bg-gray-200 rounded" />
      <div class="h-5 w-[92%] bg-gray-200 rounded" />
      <div class="h-5 w-2/3 bg-gray-200 rounded" />
    </div>
  </div>

  <div
    v-else-if="!!data"
    class="mt-12 rounded-2xl p-6 sm:p-8 border relative overflow-hidden transition-colors duration-300"
    :class="[emotion.theme.border]"
  >
    <div class="absolute -top-4 -right-4 text-[6rem] opacity-5 select-none grayscale-0 pointer-events-none transition-transform group-hover:scale-110">
      {{ emotion.icon }}
    </div>

    <div class="relative z-10">
      <div class="flex flex-wrap items-center justify-between gap-3 mb-4">
        <div class="flex items-center gap-3">
          <div class="text-sm font-bold uppercase tracking-wider" :class="emotion.theme.main">
            AI 분석 리포트
          </div>

          <EmotionBadge :emotion-id="data.emotionTypeId" />
        </div>

        <span class="text-xs font-medium text-gray-500 shrink-0">{{ formattedDate }}</span>
      </div>

      <div>
        <p class="text-gray-900 leading-relaxed break-keep">
          {{ data.content }}
        </p>
      </div>
    </div>
  </div>
</template>
