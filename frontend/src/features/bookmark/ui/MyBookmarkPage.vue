<script setup lang="ts">
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import Pagination from '@/components/ui/Pagination.vue'
import { useMyBookmarksQuery } from '../queries/useMyBookmarksQuery'
import BookmarkCard from './BookmarkCard.vue'

const router = useRouter()
const route = useRoute()

// 1. Query Params 관리
const page = computed({
  get: () => Number(route.query.page) || 1,
  set: val => router.replace({ query: { ...route.query, page: val } }),
})

// 2. Data Fetching
const { data: bookmarkData, isLoading, isError } = useMyBookmarksQuery(page)

function handlePageChange(newPage: number) {
  page.value = newPage
  window.scrollTo({ top: 0, behavior: 'smooth' })
}
</script>

<template>
  <div class="max-w-5xl mx-auto px-6 py-12 lg:py-20 min-h-screen">
    <header class="mb-12 border-b border-gray-100 pb-8">
      <h1 class="text-3xl md:text-4xl font-bold text-gray-900 font-serif mb-2">
        저장한 장소
      </h1>
      <p class="text-gray-500">
        나중에 꼭 가보고 싶은 여행지들을 모아뒀어요.
      </p>
    </header>

    <div v-if="isLoading" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 lg:gap-8">
      <div v-for="i in 6" :key="i" class="rounded-2xl border border-gray-100 bg-white overflow-hidden h-80">
        <div class="h-48 bg-gray-100 animate-pulse" />
        <div class="p-5 space-y-3">
          <div class="h-5 w-3/4 bg-gray-100 rounded animate-pulse" />
          <div class="h-4 w-full bg-gray-100 rounded animate-pulse" />
        </div>
      </div>
    </div>

    <div v-else-if="isError" class="py-32 text-center text-gray-400">
      데이터를 불러오는 중 문제가 발생했습니다.
    </div>

    <div v-else-if="!bookmarkData || bookmarkData.content.length === 0" class="py-40 text-center bg-gray-50 rounded-3xl border border-dashed border-gray-200">
      <p class="text-gray-400 mb-6 font-medium">
        아직 저장한 장소가 없습니다.
      </p>
      <router-link
        to="/discover"
        class="inline-flex items-center px-6 py-3 bg-emerald-600 text-white font-bold rounded-xl hover:bg-emerald-700 transition-colors shadow-lg shadow-emerald-200"
      >
        여행지 둘러보러 가기
      </router-link>
    </div>

    <div v-else>
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 lg:gap-8 mb-12">
        <router-link
          v-for="bookmark in bookmarkData.content"
          :key="bookmark.id"
          :to="`/place/${bookmark.id}`"
          class="group block"
        >
          <BookmarkCard :bookmark="bookmark" />
        </router-link>
      </div>

      <div class="flex justify-center">
        <Pagination
          :current-page="bookmarkData.currentPage"
          :total-pages="bookmarkData.totalPages"
          :has-next="bookmarkData.hasNext"
          :has-prev="bookmarkData.hasPrev"
          @change="handlePageChange"
        />
      </div>
    </div>
  </div>
</template>
