<script setup lang="ts">
import { useActivityCalendarQuery } from '../../queries/useActivityCalendarQuery'
import ActivityCalendarCell from './ActivityCalendarCell.vue'

const WEEKDAYS = ['일', '월', '화', '수', '목', '금', '토']

// 복잡한 로직은 훅으로 대체
const {
  currentYear,
  currentMonth,
  isCurrentMonth,
  calendarDays,
  isPending,
  moveMonth,
} = useActivityCalendarQuery()
</script>

<template>
  <div class="w-full max-w-sm mx-auto bg-white border border-gray-200 rounded-xl p-6 shadow-sm">
    <div class="flex justify-between items-center mb-6">
      <h3 class="text-lg font-bold text-gray-900">
        {{ currentYear }}년 {{ currentMonth }}월
      </h3>
      <div class="flex">
        <Button
          icon variant="ghost"
          class="p-2 hover:bg-gray-100 rounded-full transition-colors text-gray-600"
          @click="moveMonth(-1)"
        >
          &lt;
        </Button>
        <Button
          icon variant="ghost"
          :disabled="isCurrentMonth"
          class="p-2 rounded-full transition-colors text-gray-600 disabled:opacity-30 disabled:cursor-not-allowed hover:bg-gray-100"
          @click="moveMonth(1)"
        >
          &gt;
        </Button>
      </div>
    </div>

    <div class="grid grid-cols-7 mb-2 text-center">
      <div
        v-for="(day, i) in WEEKDAYS" :key="day"
        class="text-xs font-medium py-1"
        :class="i === 0 ? 'text-red-500' : 'text-gray-400'"
      >
        {{ day }}
      </div>
    </div>

    <div class="grid grid-cols-7 gap-2">
      <template v-if="isPending && !calendarDays.length">
        <div v-for="i in 35" :key="i" class="aspect-square rounded-md bg-gray-50 animate-pulse" />
      </template>

      <template v-else>
        <div v-for="(item, index) in calendarDays" :key="index">
          <div v-if="item === null" class="aspect-square" />
          <ActivityCalendarCell v-else :item="item" />
        </div>
      </template>
    </div>

    <div class="mt-8">
      <RouterLink to="/diary/write">
        <Button variant="primary" size="lg" full-width>
          오늘의 기록 남기기
        </Button>
      </RouterLink>
    </div>
  </div>
</template>
