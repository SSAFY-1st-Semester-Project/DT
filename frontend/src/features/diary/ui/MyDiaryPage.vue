<script setup lang="ts">
import { ArrowRightIcon, CalendarIcon, GhostIcon } from 'lucide-vue-next'
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import Pagination from '@/components/ui/Pagination.vue'
import { useMyDiariesQuery } from '@/features/diary/queries/useMyDiariesQuery'
import MyDiaryCard from './my-diary/MyDiaryCard.vue'

const router = useRouter()
const route = useRoute()

// 1. Query Params 관리
const page = computed({
  get: () => Number(route.query.page) || 1,
  set: val => router.replace({ query: { ...route.query, page: val } }),
})

const dateFilter = computed({
  get: () => {
    if (route.query.date) {
      return route.query.date as string
    }

    const now = new Date()
    const year = now.getFullYear()
    const month = String(now.getMonth() + 1).padStart(2, '0')
    const day = String(now.getDate()).padStart(2, '0')

    return `${year}-${month}-${day}`
  },
  set: (val) => {
    router.replace({
      query: { ...route.query, date: val || undefined, page: 1 },
    })
  },
})

const PAGE_SIZE = 10

const { data: diariesData, isLoading, isError } = useMyDiariesQuery(dateFilter, page, PAGE_SIZE)

function handlePageChange(newPage: number) {
  page.value = newPage
  window.scrollTo({ top: 0, behavior: 'smooth' })
}
</script>

<template>
  <div class="max-w-4xl mx-auto px-6 py-12 lg:py-20 min-h-screen">
    <header class="mb-12 border-b border-gray-100 pb-8">
      <div class="flex flex-col md:flex-row md:items-end justify-between gap-6">
        <div>
          <h1 class="text-3xl md:text-4xl font-bold text-gray-900 font-serif leading-tight mb-2">
            나의 여행 기록
          </h1>
          <p class="text-gray-500">
            소중한 순간들을 다시 꺼내보세요.
          </p>
        </div>

        <div class="flex items-center gap-2">
          <div class="relative group">
            <CalendarIcon class="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-gray-400 group-focus-within:text-indigo-600 transition-colors" />
            <input
              v-model="dateFilter"
              type="date"
              class="pl-10 pr-4 py-2.5 bg-gray-50 border border-gray-200 rounded-lg text-sm font-medium outline-none focus:border-indigo-600 focus:ring-2 focus:ring-indigo-600/10 transition-all cursor-pointer text-gray-700"
            >
          </div>
        </div>
      </div>
    </header>

    <div v-if="isLoading" class="animate-pulse space-y-12">
      <div v-for="i in 3" :key="i" class="flex flex-col md:flex-row gap-6 md:gap-10 py-12 border-b border-gray-100 last:border-0">
        <div class="w-32 flex flex-col gap-2">
          <div class="h-8 w-12 bg-gray-200 rounded" />
          <div class="h-4 w-16 bg-gray-200 rounded" />
        </div>
        <div class="flex-1 space-y-6">
          <div class="h-4 w-48 bg-gray-200 rounded" />
          <div class="w-full max-w-lg aspect-video bg-gray-200 rounded-xl" />
          <div class="space-y-3">
            <div class="h-4 w-full bg-gray-200 rounded" />
            <div class="h-4 w-2/3 bg-gray-200 rounded" />
          </div>
        </div>
      </div>
    </div>

    <div v-else-if="isError" class="py-20 text-center text-gray-400">
      기록을 불러오는 중 문제가 발생했습니다.
    </div>

    <div v-else-if="!diariesData || diariesData?.content.length === 0" class="py-16 flex flex-col items-center">
      <p class="mb-4 text-gray-400">
        <GhostIcon :size="64" />
      </p>
      <p class="mb-6 text-sm">
        이 날은 일기를 작성하지 않았습니다.
      </p>
      <router-link to="/me" class="text-primary font-medium hover:underline">
        내 정보로 돌아가기
      </router-link>
    </div>

    <div v-else>
      <div class="flex flex-col">
        <MyDiaryCard
          v-for="diary in diariesData.content"
          :key="diary.id"
          :diary="diary"
        />
      </div>

      <div class="mt-12 flex justify-center">
        <Pagination
          :current-page="diariesData.currentPage"
          :total-pages="diariesData.totalPages"
          :has-next="diariesData.hasNext"
          :has-prev="diariesData.hasPrev"
          @change="handlePageChange"
        />
      </div>
    </div>
  </div>
</template>
