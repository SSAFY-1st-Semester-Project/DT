<script setup lang="ts">
import type { DiaryLog } from '../../types/domain'
import ActivityCalendarTooltip from './ActivityCalendarTooltip.vue'

const props = defineProps<{
  item: DiaryLog
}>()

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

// 스타일 계산 로직
const cellClass = computed(() => {
  if (isFuture.value)
    return 'bg-transparent text-gray-300 cursor-default'
  if (props.item.count === 0)
    return 'bg-gray-100 text-gray-400 hover:bg-gray-200'
  if (props.item.count === 1)
    return 'bg-gray-300 text-gray-700 hover:bg-gray-400'
  return 'bg-gray-500 text-white hover:bg-gray-600'
})
</script>

<template>
  <div
    v-if="isFuture"
    class="aspect-square flex items-center justify-center rounded-md text-xs font-medium transition-all"
    :class="cellClass"
  >
    {{ dayNumber }}
  </div>

  <ActivityCalendarTooltip v-else :item="item">
    <div
      class="aspect-square flex items-center justify-center rounded-md text-xs font-medium transition-all duration-200 cursor-pointer relative"
      :class="cellClass"
    >
      {{ dayNumber }}
      <span v-if="item.count > 0" class="absolute bottom-1 w-0.5 h-0.5 bg-white/50 rounded-full" />
    </div>
  </ActivityCalendarTooltip>
</template>
