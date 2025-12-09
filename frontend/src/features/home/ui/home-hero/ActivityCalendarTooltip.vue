<script setup lang="ts">
import type { DiaryLog } from '../../types/domain'

defineProps<{
  item: DiaryLog
}>()

// 날짜 문자열을 받아서 'M월 D일' 형태로 변환하는 함수
function formatDate(dateStr: string) {
  if (!dateStr)
    return ''
  const date = new Date(dateStr)
  // getMonth()는 0부터 시작하니까 +1 해줘야 함
  return `${date.getMonth() + 1}월 ${date.getDate()}일`
}
</script>

<template>
  <Tooltip side="top" :delay-duration="100">
    <slot />

    <template #content>
      <div class="flex flex-col items-center gap-1 max-w-[200px]">
        <span class="text-[10px] text-gray-400 font-mono">
          {{ formatDate(item.visitDate) }}
        </span>

        <div v-if="item.count !== 0">
          {{ item.count }}건
        </div>

        <template v-else>
          <span class="font-bold text-sm text-gray-400">기록 없음</span>
        </template>
      </div>
    </template>
  </Tooltip>
</template>
