<script setup lang="ts">
import { ChevronLeftIcon, MapPinIcon } from 'lucide-vue-next' // 아이콘 (설치된 라이브러리에 맞게)
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAttractionDiariesQuery } from '@/features/place/queries/useAttractionDiariesQuery'
// 1. 여행지 상세 정보 쿼리 가져오기 (이미 만든 것 재사용!)
import { usePlaceDetailQuery } from '@/features/place/queries/usePlaceDetailQuery'

const route = useRoute()
const router = useRouter()

const placeId = computed(() => Number(route.params.id))
const page = computed({
  get: () => Number(route.query.page) || 1,
  set: val => router.replace({ query: { ...route.query, page: val } }),
})

const PAGE_SIZE = 1

// 2. 여행지 정보와 일기 목록을 병렬로 조회
const { data: place } = usePlaceDetailQuery(placeId)
const { data: diariesData, isLoading, isError } = useAttractionDiariesQuery(placeId, page, PAGE_SIZE)

function handlePageChange(newPage: number) {
  page.value = newPage
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

// 돌아가기 핸들러
function goBack() {
  router.push(`/place/${placeId.value}`)
}
</script>

<template>
  <div class="max-w-4xl mx-auto px-6 py-12 lg:py-20">
    <header v-if="place" class="mb-4 border-b border-gray-100 pb-8">
      <Button
        variant="ghost"
        class="group flex items-center gap-1 text-sm text-gray-500 hover:text-gray-900 mb-6 transition-colors -translate-x-4"
        @click="goBack"
      >
        <ChevronLeftIcon class="w-4 h-4 transition-transform group-hover:-translate-x-1" />
        <span>돌아가기</span>
      </Button>

      <div class="flex flex-col md:flex-row md:items-end justify-between gap-6">
        <div>
          <div class="flex items-center gap-2 text-indigo-600 font-bold text-sm mb-2">
            <MapPinIcon class="w-4 h-4" />
            <span>{{ place.address }}</span>
          </div>
          <h1 class="text-3xl md:text-4xl font-bold text-gray-900 font-serif leading-tight">
            {{ place.name }}의<br class="hidden md:block"> 여행 기록
          </h1>
        </div>

        <p class="text-gray-500 max-w-sm text-sm md:text-right leading-relaxed">
          <span class="font-bold">
            {{ diariesData?.totalElements || 0 }}
          </span>명의 일기를 확인해 보세요.
        </p>
      </div>
    </header>

    <div v-else class="mb-16 pb-8 border-b border-gray-100 animate-pulse">
      <div class="h-4 w-32 bg-gray-200 rounded mb-6" />
      <div class="flex flex-col md:flex-row md:items-end justify-between gap-6">
        <div class="space-y-3">
          <div class="h-4 w-48 bg-gray-200 rounded" /> <div class="h-10 w-64 bg-gray-200 rounded" />
        </div>
        <div class="h-4 w-40 bg-gray-200 rounded md:text-right" />
      </div>
    </div>

    <div v-if="isLoading" class="animate-pulse">
      <div class="flex flex-col md:flex-row gap-6 md:gap-10 py-12 border-b border-gray-100 last:border-0">
        <div class="shrink-0 flex md:flex-col items-center md:items-start gap-2">
          <div class="w-10 h-10 md:w-12 md:h-12 bg-gray-200 rounded" />
          <div class="w-16 h-4 bg-gray-200 rounded" />
        </div>

        <div class="flex-1 min-w-0 space-y-6">
          <div class="flex items-center gap-2">
            <div class="w-8 h-8 rounded-full bg-gray-200" />
            <div class="w-24 h-4 bg-gray-200 rounded" />
          </div>

          <div class="w-full max-w-lg aspect-4/3 bg-gray-200 rounded-lg" />

          <div class="space-y-3 max-w-2xl">
            <div class="h-4 bg-gray-200 rounded w-full" />
            <div class="h-4 bg-gray-200 rounded w-11/12" />
            <div class="h-4 bg-gray-200 rounded w-4/5" />
          </div>
        </div>
      </div>
    </div>

    <div v-else-if="isError" class="py-20 text-center text-gray-400">
      기록을 불러오는 중 문제가 발생했습니다.
    </div>

    <div v-else-if="!diariesData || diariesData?.content.length === 0" class="py-20 text-center text-gray-400 bg-gray-50 rounded-2xl">
      <p class="mb-2">
        아직 작성된 일기가 없습니다.
      </p>
      <button class="text-indigo-600 underline text-sm hover:text-indigo-800" @click="goBack">
        첫 번째 기록의 주인공이 되어보세요!
      </button>
    </div>

    <div v-else>
      <div class="flex flex-col">
        <DiaryPost
          v-for="diary in diariesData.content"
          :key="diary.diaryId"
          :diary="diary"
        />
      </div>

      <Pagination
        :current-page="diariesData.currentPage"
        :total-pages="diariesData.totalPages"
        :has-next="diariesData.hasNext"
        :has-prev="diariesData.hasPrev"
        @change="handlePageChange"
      />
    </div>
  </div>
</template>
