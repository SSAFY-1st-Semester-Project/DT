<script setup lang="ts">
import type { DiaryLog } from '../model/types'

defineProps<{
  item: DiaryLog
}>()
</script>

<template>
  <Tooltip side="top" :delay-duration="100">
    <slot />

    <template #content>
      <div class="flex flex-col items-center gap-1 max-w-[200px]">
        <span class="text-[10px] text-gray-400 font-mono">{{ item.date }}</span>

        <div v-if="item.count != 0">
          {{ item.count }}건
        </div>

        <template v-else>
          <span class="font-bold text-sm text-gray-400">기록 없음</span>
        </template>
      </div>
    </template>
  </Tooltip>
</template>