<script setup lang="ts">
import { CalendarIcon, GhostIcon } from 'lucide-vue-next'
import Pagination from '@/components/ui/Pagination.vue'
import { useMyDiariesQuery } from '../queries/useMyDiariesQuery'
import ActivityCalendar from './calendar/ActivityCalendar.vue'
import MyDiaryCard from './my-diary/MyDiaryCard.vue'

const router = useRouter()
const route = useRoute()

// 1. URL Query Params와 양방향 바인딩
const page = computed({
  get: () => Number(route.query.page) || 1,
  set: val => router.replace({ query: { ...route.query, page: val } }),
})

const dateFilter = computed({
  get: () => {
    const dateParam = route.query.date as string
    const isValidFormat = /^\d{4}-\d{2}-\d{2}$/.test(dateParam)

    if (isValidFormat) {
      return dateParam
    }

    const now = new Date()
    return now.toISOString().split('T')[0] ?? null
  },
  set: (val) => {
    router.replace({
      query: { ...route.query, date: val || undefined, page: 1 },
    })
  },
})

// 2. 데이터 페칭 (dateFilter가 바뀌면 자동으로 다시 호출됨)
const PAGE_SIZE = 10
const { data: diariesData, isLoading, isError } = useMyDiariesQuery(dateFilter, page, PAGE_SIZE)

function handlePageChange(newPage: number) {
  page.value = newPage
  window.scrollTo({ top: 0, behavior: 'smooth' })
}
</script>

<template>
  <div class="max-w-6xl mx-auto px-6 py-12 lg:py-20 min-h-screen">
    <header class="mb-10">
      <h1 class="text-3xl md:text-4xl font-bold text-gray-900 font-serif leading-tight mb-2">
        나의 여행 기록
      </h1>
      <p class="text-gray-500">
        소중한 순간들을 캘린더에 담아보세요.
      </p>
    </header>

    <div class="flex flex-col lg:flex-row gap-10 items-start">
      <main class="flex-1 min-w-0 order-2 lg:order-1 w-full">
        <div v-if="isLoading" class="space-y-8 animate-pulse">
          <div v-for="i in 3" :key="i" class="flex flex-col gap-4 py-6 border-b border-gray-100">
            <div class="h-64 w-full bg-gray-100 rounded-2xl" />
            <div class="space-y-2">
              <div class="h-6 w-3/4 bg-gray-100 rounded" />
              <div class="h-4 w-1/2 bg-gray-100 rounded" />
            </div>
          </div>
        </div>

        <div v-else-if="isError" class="py-20 text-center text-gray-400 bg-gray-50 rounded-2xl">
          기록을 불러오는 중 문제가 발생했습니다.
        </div>

        <div v-else-if="!diariesData || diariesData?.content.length === 0" class="py-20 flex flex-col items-center bg-gray-50 rounded-3xl border border-dashed border-gray-200">
          <p class="mb-4 text-gray-300">
            <GhostIcon :size="48" />
          </p>
          <p class="text-gray-500 font-medium">
            {{ dateFilter }}에 작성된 일기가 없습니다.
          </p>
          <router-link to="/write" class="mt-4 text-sm text-primary font-bold hover:underline">
            오늘의 기록 남기러 가기
          </router-link>
        </div>

        <div v-else>
          <div class="flex flex-col gap-8">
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
      </main>

      <aside class="w-full lg:w-[360px] shrink-0 order-1 lg:order-2">
        <div class="sticky top-24 space-y-6">
          <div>
            <ActivityCalendar />
          </div>

          <div class="bg-gray-50 rounded-2xl p-5 hidden lg:block">
            <h3 class="font-bold text-gray-900 mb-2 text-sm">
              💡 기록 팁
            </h3>
            <p class="text-xs text-gray-500 leading-relaxed">
              날짜를 클릭하면 해당 날짜의 일기를 모아볼 수 있습니다.
              꾸준히 기록하여 나만의 여행 지도를 완성해보세요.
            </p>
          </div>
        </div>
      </aside>
    </div>
  </div>
</template>
