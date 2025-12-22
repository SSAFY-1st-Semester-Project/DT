<script setup lang="ts">
import type { DiaryLog } from '@/features/diary/types/domain'
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import ActivityCalendarTooltip from './ActivityCalendarTooltip.vue'

const props = defineProps<{
  item: DiaryLog
}>()

const router = useRouter()
const today = new Date()
today.setHours(0, 0, 0, 0)

const isFuture = computed(() => {
  const targetDate = new Date(props.item.visitDate)
  targetDate.setHours(0, 0, 0, 0)
  return targetDate > today
})

const dayNumber = computed(() => {
  return Number.parseInt(props.item.visitDate.split('-')[2] ?? '0', 10)
})

// 링크 경로 생성 함수
function getDiaryLink(dateStr: string) {
  const date = dateStr.split('T')[0]
  return `/me/diary?date=${date}`
}

// 클릭 가능 여부 확인
const isClickable = computed(() => {
  return !isFuture.value && props.item.count > 0
})

// 클릭 핸들러
function handleCellClick() {
  if (!isClickable.value)
    return
  router.push(getDiaryLink(props.item.visitDate))
}

const cellClass = computed(() => {
  if (isFuture.value)
    return 'bg-transparent text-gray-200 cursor-default'
  if (props.item.count === 0)
    return 'bg-gray-50 text-gray-300 cursor-default' // count 0이면 커서 기본값
  if (props.item.count === 1)
    return 'bg-primary/20 text-primary hover:bg-primary/30 cursor-pointer'
  return 'bg-primary text-white hover:bg-primary/90 cursor-pointer'
})
</script>

<template>
  <div @click="handleCellClick">
    <div
      v-if="isFuture"
      class="aspect-square flex items-center justify-center rounded-md text-[10px] font-medium transition-all"
      :class="cellClass"
    >
      {{ dayNumber }}
    </div>

    <ActivityCalendarTooltip v-else :item="item">
      <div
        class="aspect-square flex items-center justify-center rounded-md text-[10px] font-medium transition-all duration-200 relative"
        :class="cellClass"
      >
        {{ dayNumber }}
        <span
          v-if="item.count > 0"
          class="absolute bottom-1 w-0.5 h-0.5 rounded-full"
          :class="item.count === 1 ? 'bg-primary' : 'bg-white/60'"
        />
      </div>
    </ActivityCalendarTooltip>
  </div>
</template>
